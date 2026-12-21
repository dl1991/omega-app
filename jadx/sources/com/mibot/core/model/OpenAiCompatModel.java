package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.usage.ModelHttpAttempts;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 N2\u00020\u0001:\u0001NB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eH\u0096@¢\u0006\u0002\u0010\"JF\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%H\u0096@¢\u0006\u0002\u0010'JD\u0010(\u001a\u00020)2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020+H\u0082@¢\u0006\u0002\u0010-J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u001e2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u001eH\u0002J\u0010\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020/H\u0002J\"\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u00032\u0006\u00108\u001a\u00020\u0003H\u0002J\u0010\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020!H\u0002J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020/0\u001e2\u0006\u00102\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020+H\u0002J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?H\u0002J\u0018\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0017H\u0002J\u001e\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017\u0018\u00010E2\u0006\u00102\u001a\u00020\u001fH\u0002J\u0018\u0010F\u001a\u00020/2\u0006\u00102\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020+H\u0002J\u0010\u0010G\u001a\u00020+2\u0006\u00108\u001a\u00020\u0003H\u0002J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e2\u0006\u00108\u001a\u00020\u0003H\u0002J\u0010\u0010I\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020\u0003H\u0002J\u0014\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/mibot/core/model/OpenAiCompatModel;", "Lcom/mibot/core/model/StreamingChatModel;", "baseUrl", "", "apiKey", "model", "capabilities", "Lcom/mibot/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "reasoningField", "headers", "", "reasoningEffort", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getCapabilities", "()Lcom/mibot/core/model/Capabilities;", HintConstants.AUTOFILL_HINT_NAME, "getName", "()Ljava/lang/String;", "endpoint", "declaredVia", "Lcom/mibot/core/model/ReasoningVia;", "json", "Lkotlinx/serialization/json/Json;", "complete", "Lcom/mibot/core/model/ModelReply;", "system", "messages", "", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "request", "Lokhttp3/Request;", "stream", "", "includeUsage", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withCacheMarks", "Lkotlinx/serialization/json/JsonObject;", "wire", "marked", "m", "mapError", "Lcom/mibot/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "retryAfter", ChatSearchUnits.BODY, "toolJson", "t", "serialize", "replayReasoning", "textOf", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/model/Part;", "thinking", "Lcom/mibot/core/model/Part$Thinking;", "text", "via", "replayable", "Lkotlin/Pair;", "assistantJson", "looksLikeEvents", "eventsOf", "parse", "parseUsage", "Lcom/mibot/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAiCompatModel implements StreamingChatModel {
    private static final JsonObject EPHEMERAL;

    @Deprecated
    public static final String STREAM_DONE = "[DONE]";
    private final String apiKey;
    private final Capabilities capabilities;
    private final ReasoningVia declaredVia;
    private final String endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;
    private final String reasoningEffort;
    private static final Companion Companion = new Companion(null);
    private static final Set<String> MARKABLE_ROLES = SetsKt.setOf((Object[]) new String[]{"system", "user", "tool"});

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.OpenAiCompatModel", f = "OpenAiCompatModel.kt", i = {0, 1}, l = {58, 58}, m = "complete", n = {"this", "this"}, s = {"L$0", "L$0"})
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
            return OpenAiCompatModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.OpenAiCompatModel", f = "OpenAiCompatModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4}, l = {72, 72, 76, 76, 81}, m = "completeStreaming", n = {"this", "system", "messages", "tools", "onText", "stream", "this", "system", "messages", "tools", "onText", "stream", "this", "system", "messages", "tools", "onText", "stream", "this", "system", "messages", "tools", "onText", "stream", "onText"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    static final class C12361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C12361(Continuation<? super C12361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiCompatModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    public OpenAiCompatModel(String baseUrl, String apiKey, String model, Capabilities capabilities, OkHttpClient http, String reasoningField, Map<String, String> headers, String reasoningEffort) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.apiKey = apiKey;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.headers = headers;
        this.reasoningEffort = reasoningEffort;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/chat/completions";
        this.declaredVia = ReasoningVia.INSTANCE.ofField(reasoningField);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    public /* synthetic */ OpenAiCompatModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, String str4, Map map, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str5);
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

    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/model/OpenAiCompatModel$Companion;", "", "<init>", "()V", "MARKABLE_ROLES", "", "", "getMARKABLE_ROLES", "()Ljava/util/Set;", "EPHEMERAL", "Lkotlinx/serialization/json/JsonObject;", "getEPHEMERAL", "()Lkotlinx/serialization/json/JsonObject;", "STREAM_DONE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set<String> getMARKABLE_ROLES() {
            return OpenAiCompatModel.MARKABLE_ROLES;
        }

        public final JsonObject getEPHEMERAL() {
            return OpenAiCompatModel.EPHEMERAL;
        }
    }

    static {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "ephemeral");
        EPHEMERAL = builder$iv.build();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.model.ChatModel
    public Object complete(String system, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) throws ModelError {
        AnonymousClass1 anonymousClass1;
        OpenAiCompatModel openAiCompatModel;
        Object objRequest$default;
        HttpSupport httpSupport;
        OkHttpClient okHttpClient;
        Object objExecute;
        RawResponse response;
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
                openAiCompatModel = this;
                HttpSupport httpSupport2 = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient2 = openAiCompatModel.http;
                anonymousClass1.L$0 = openAiCompatModel;
                anonymousClass1.L$1 = httpSupport2;
                anonymousClass1.L$2 = okHttpClient2;
                anonymousClass1.label = 1;
                objRequest$default = request$default(openAiCompatModel, system, list, list2, false, false, anonymousClass1, 16, null);
                if (objRequest$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                httpSupport = httpSupport2;
                okHttpClient = okHttpClient2;
                anonymousClass1.L$0 = openAiCompatModel;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objExecute = httpSupport.execute(okHttpClient, (Request) objRequest$default, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (RawResponse) objExecute;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (!(200 > status && status < 300)) {
                    throw openAiCompatModel.mapError(status, retryAfter, text);
                }
                if (!openAiCompatModel.looksLikeEvents(text)) {
                    return openAiCompatModel.parse(text);
                }
                OpenAiStream stream = new OpenAiStream(new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.complete$lambda$1((String) obj);
                    }
                }, new OpenAiCompatModel$complete$stream$2(openAiCompatModel), new OpenAiCompatModel$complete$stream$3(openAiCompatModel));
                response.replay(openAiCompatModel.eventsOf(text), new AnonymousClass2(stream));
                return stream.finish();
            case 1:
                OkHttpClient okHttpClient3 = (OkHttpClient) anonymousClass1.L$2;
                HttpSupport httpSupport3 = (HttpSupport) anonymousClass1.L$1;
                OpenAiCompatModel openAiCompatModel2 = (OpenAiCompatModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                openAiCompatModel = openAiCompatModel2;
                httpSupport = httpSupport3;
                okHttpClient = okHttpClient3;
                objRequest$default = $result;
                anonymousClass1.L$0 = openAiCompatModel;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                objExecute = httpSupport.execute(okHttpClient, (Request) objRequest$default, anonymousClass1);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                response = (RawResponse) objExecute;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (!(200 > status && status < 300)) {
                    throw openAiCompatModel.mapError(status, retryAfter, text);
                }
                if (!openAiCompatModel.looksLikeEvents(text)) {
                    return openAiCompatModel.parse(text);
                }
                OpenAiStream stream2 = new OpenAiStream(new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.complete$lambda$1((String) obj);
                    }
                }, new OpenAiCompatModel$complete$stream$2(openAiCompatModel), new OpenAiCompatModel$complete$stream$3(openAiCompatModel));
                response.replay(openAiCompatModel.eventsOf(text), new AnonymousClass2(stream2));
                return stream2.finish();
            case 2:
                OpenAiCompatModel openAiCompatModel3 = (OpenAiCompatModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                openAiCompatModel = openAiCompatModel3;
                objExecute = $result;
                response = (RawResponse) objExecute;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (!(200 > status && status < 300)) {
                    throw openAiCompatModel.mapError(status, retryAfter, text);
                }
                if (!openAiCompatModel.looksLikeEvents(text)) {
                    return openAiCompatModel.parse(text);
                }
                OpenAiStream stream3 = new OpenAiStream(new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.complete$lambda$1((String) obj);
                    }
                }, new OpenAiCompatModel$complete$stream$2(openAiCompatModel), new OpenAiCompatModel$complete$stream$3(openAiCompatModel));
                response.replay(openAiCompatModel.eventsOf(text), new AnonymousClass2(stream3));
                return stream3.finish();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function1<String, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OpenAiStream.class, "accept", "accept(Ljava/lang/String;)Z", 8);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) throws ModelError.ContextTooLong, ModelError.BadResponse {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0) throws ModelError.ContextTooLong, ModelError.BadResponse {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((OpenAiStream) this.receiver).accept(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit complete$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0178  */
    /* JADX WARN: Code duplicated, block: B:27:0x018a  */
    /* JADX WARN: Code duplicated, block: B:29:0x019c  */
    /* JADX WARN: Code duplicated, block: B:31:0x01e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:35:0x020e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x020f  */
    /* JADX WARN: Code duplicated, block: B:38:0x021d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0224  */
    /* JADX WARN: Code duplicated, block: B:43:0x023f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0245  */
    /* JADX WARN: Code duplicated, block: B:48:0x0249  */
    /* JADX WARN: Code duplicated, block: B:50:0x024d  */
    /* JADX WARN: Code duplicated, block: B:52:0x025b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0271 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0272  */
    /* JADX WARN: Code duplicated, block: B:59:0x0291  */
    /* JADX WARN: Code duplicated, block: B:64:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x02de  */
    /* JADX WARN: Code duplicated, block: B:77:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x030f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0348  */
    /* JADX WARN: Code duplicated, block: B:91:0x034e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0351  */
    /* JADX WARN: Code duplicated, block: B:96:0x0356  */
    /* JADX WARN: Code duplicated, block: B:99:0x0299 A[SYNTHETIC] */
    @Override // com.mibot.core.model.StreamingChatModel
    public Object completeStreaming(String system, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C12361 c12361;
        Object objRequest$default;
        Function1<? super String, Unit> function2;
        List<Message> list3;
        OpenAiCompatModel openAiCompatModel;
        OkHttpClient okHttpClient;
        HttpSupport httpSupport;
        OpenAiStream stream;
        List<ToolSpec> list4;
        String system2;
        int i;
        Object objStream;
        List<Message> list5;
        String system3;
        Function1<? super String, Unit> function3;
        List<ToolSpec> list6;
        OpenAiCompatModel openAiCompatModel2;
        RawResponse response;
        boolean z;
        OpenAiCompatModel openAiCompatModel3;
        String system4;
        OpenAiStream stream2;
        HttpSupport httpSupport2;
        OkHttpClient okHttpClient2;
        OpenAiCompatModel openAiCompatModel4;
        String system5;
        Object objRequest;
        OpenAiStream stream3;
        HttpSupport httpSupport3;
        List<Message> list7;
        OpenAiCompatModel openAiCompatModel5;
        String system6;
        OkHttpClient okHttpClient3;
        Object objStream2;
        OpenAiStream stream4;
        Function1<? super String, Unit> function4;
        List<ToolSpec> list8;
        OpenAiCompatModel openAiCompatModel6;
        int status;
        String retryAfter;
        String text;
        boolean z2;
        boolean z3;
        Collection destination$iv$iv;
        String p0;
        boolean z4;
        String str;
        Object objComplete;
        Function1<? super String, Unit> function5;
        Collection destination$iv$iv2;
        String p1;
        boolean z5;
        if (continuation instanceof C12361) {
            c12361 = (C12361) continuation;
            if ((c12361.label & Integer.MIN_VALUE) != 0) {
                c12361.label -= Integer.MIN_VALUE;
            } else {
                c12361 = new C12361(continuation);
            }
        } else {
            c12361 = new C12361(continuation);
        }
        Object $result = c12361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12361.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                OpenAiStream stream5 = new OpenAiStream(function1, new OpenAiCompatModel$completeStreaming$stream$1(this), new OpenAiCompatModel$completeStreaming$stream$2(this));
                HttpSupport httpSupport4 = HttpSupport.INSTANCE;
                OkHttpClient okHttpClient4 = this.http;
                c12361.L$0 = this;
                c12361.L$1 = system;
                c12361.L$2 = list;
                c12361.L$3 = list2;
                c12361.L$4 = function1;
                c12361.L$5 = stream5;
                c12361.L$6 = httpSupport4;
                c12361.L$7 = okHttpClient4;
                c12361.label = 1;
                objRequest$default = request$default(this, system, list, list2, true, false, c12361, 16, null);
                if (objRequest$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function2 = function1;
                list3 = list;
                openAiCompatModel = this;
                okHttpClient = okHttpClient4;
                httpSupport = httpSupport4;
                stream = stream5;
                list4 = list2;
                system2 = system;
                OpenAiCompatModel$completeStreaming$response$1 openAiCompatModel$completeStreaming$response$1 = new OpenAiCompatModel$completeStreaming$response$1(stream);
                c12361.L$0 = openAiCompatModel;
                c12361.L$1 = system2;
                c12361.L$2 = list3;
                c12361.L$3 = list4;
                c12361.L$4 = function2;
                c12361.L$5 = stream;
                c12361.L$6 = null;
                c12361.L$7 = null;
                i = 2;
                c12361.label = 2;
                objStream = httpSupport.stream(okHttpClient, (Request) objRequest$default, openAiCompatModel$completeStreaming$response$1, c12361);
                if (objStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list3;
                system3 = system2;
                function3 = function2;
                OpenAiCompatModel openAiCompatModel7 = openAiCompatModel;
                list6 = list4;
                openAiCompatModel2 = openAiCompatModel7;
                response = (RawResponse) objStream;
                if (response.getStatus() != 400) {
                    z = false;
                } else {
                    if (StringsKt.contains$default((CharSequence) response.getBody(), (CharSequence) "stream_options", false, i, (Object) null)) {
                        stream2 = new OpenAiStream(function3, new C12372(openAiCompatModel2), new AnonymousClass3(openAiCompatModel2));
                        httpSupport2 = HttpSupport.INSTANCE;
                        okHttpClient2 = openAiCompatModel2.http;
                        c12361.L$0 = openAiCompatModel2;
                        c12361.L$1 = system3;
                        c12361.L$2 = list5;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream2;
                        c12361.L$6 = httpSupport2;
                        c12361.L$7 = okHttpClient2;
                        c12361.label = 3;
                        z = false;
                        openAiCompatModel4 = openAiCompatModel2;
                        system5 = system3;
                        objRequest = openAiCompatModel2.request(system3, list5, list6, true, false, c12361);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream3 = stream2;
                        httpSupport3 = httpSupport2;
                        list7 = list5;
                        openAiCompatModel5 = openAiCompatModel4;
                        system6 = system5;
                        okHttpClient3 = okHttpClient2;
                        AnonymousClass4 anonymousClass4 = new AnonymousClass4(stream3);
                        c12361.L$0 = openAiCompatModel5;
                        c12361.L$1 = system6;
                        c12361.L$2 = list7;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream3;
                        c12361.L$6 = null;
                        c12361.L$7 = null;
                        c12361.label = 4;
                        objStream2 = httpSupport3.stream(okHttpClient3, (Request) objRequest, anonymousClass4, c12361);
                        if (objStream2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream4 = stream3;
                        function4 = function3;
                        list8 = list6;
                        openAiCompatModel6 = openAiCompatModel5;
                        function3 = function4;
                        list5 = list7;
                        system4 = system6;
                        openAiCompatModel3 = openAiCompatModel6;
                        list6 = list8;
                        stream = stream4;
                        response = (RawResponse) objStream2;
                        status = response.getStatus();
                        retryAfter = response.getRetryAfter();
                        text = response.getBody();
                        if (200 <= status || status >= 300) {
                            z2 = z;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            if (text.length() > 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (z3) {
                                return stream.finish();
                            }
                            ModelReply reply = openAiCompatModel3.parse(text);
                            Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                                if (element$iv$iv instanceof Part.Text) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                                }
                            }, 30, null);
                            if (p0.length() > 0) {
                                z = true;
                            }
                            if (!z) {
                                p0 = null;
                            }
                            if (p0 != null) {
                                function3.invoke(p0);
                            }
                            return reply;
                        }
                        if (status == 400) {
                            z4 = true;
                            if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                                c12361.L$0 = function3;
                                str = null;
                                c12361.L$1 = null;
                                c12361.L$2 = null;
                                c12361.L$3 = null;
                                c12361.L$4 = null;
                                c12361.L$5 = null;
                                c12361.label = 5;
                                objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                                if (objComplete == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function5 = function3;
                                ModelReply it = (ModelReply) objComplete;
                                Iterable $this$filterIsInstanceTo$iv$iv2 = it.getParts();
                                destination$iv$iv2 = new ArrayList();
                                for (Object element$iv$iv2 : $this$filterIsInstanceTo$iv$iv2) {
                                    if (element$iv$iv2 instanceof Part.Text) {
                                        destination$iv$iv2.add(element$iv$iv2);
                                    }
                                }
                                p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                                    }
                                }, 30, null);
                                if (p1.length() > 0) {
                                    z5 = z4;
                                } else {
                                    z5 = z;
                                }
                                if (!z5) {
                                    p1 = str;
                                }
                                if (p1 != null) {
                                    function5.invoke(p1);
                                }
                                return objComplete;
                            }
                        }
                        throw openAiCompatModel3.mapError(status, retryAfter, text);
                    }
                    z = false;
                }
                openAiCompatModel3 = openAiCompatModel2;
                system4 = system3;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (200 <= status) {
                    z2 = z;
                } else {
                    z2 = z;
                }
                if (!z2) {
                    if (text.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        return stream.finish();
                    }
                    ModelReply reply2 = openAiCompatModel3.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv3 = reply2.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p0.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        function3.invoke(p0);
                    }
                    return reply2;
                }
                if (status == 400) {
                    z4 = true;
                    if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                        c12361.L$0 = function3;
                        str = null;
                        c12361.L$1 = null;
                        c12361.L$2 = null;
                        c12361.L$3 = null;
                        c12361.L$4 = null;
                        c12361.L$5 = null;
                        c12361.label = 5;
                        objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function5 = function3;
                        ModelReply it2 = (ModelReply) objComplete;
                        Iterable $this$filterIsInstanceTo$iv$iv4 = it2.getParts();
                        destination$iv$iv2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                            }
                        }, 30, null);
                        if (p1.length() > 0) {
                            z5 = z4;
                        } else {
                            z5 = z;
                        }
                        if (!z5) {
                            p1 = str;
                        }
                        if (p1 != null) {
                            function5.invoke(p1);
                        }
                        return objComplete;
                    }
                }
                throw openAiCompatModel3.mapError(status, retryAfter, text);
            case 1:
                OkHttpClient okHttpClient5 = (OkHttpClient) c12361.L$7;
                HttpSupport httpSupport5 = (HttpSupport) c12361.L$6;
                stream = (OpenAiStream) c12361.L$5;
                Function1<? super String, Unit> function6 = (Function1) c12361.L$4;
                List<ToolSpec> list9 = (List) c12361.L$3;
                List<Message> list10 = (List) c12361.L$2;
                system2 = (String) c12361.L$1;
                openAiCompatModel = (OpenAiCompatModel) c12361.L$0;
                ResultKt.throwOnFailure($result);
                list3 = list10;
                list4 = list9;
                function2 = function6;
                httpSupport = httpSupport5;
                okHttpClient = okHttpClient5;
                objRequest$default = $result;
                OpenAiCompatModel$completeStreaming$response$1 openAiCompatModel$completeStreaming$response$2 = new OpenAiCompatModel$completeStreaming$response$1(stream);
                c12361.L$0 = openAiCompatModel;
                c12361.L$1 = system2;
                c12361.L$2 = list3;
                c12361.L$3 = list4;
                c12361.L$4 = function2;
                c12361.L$5 = stream;
                c12361.L$6 = null;
                c12361.L$7 = null;
                i = 2;
                c12361.label = 2;
                objStream = httpSupport.stream(okHttpClient, (Request) objRequest$default, openAiCompatModel$completeStreaming$response$2, c12361);
                if (objStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list5 = list3;
                system3 = system2;
                function3 = function2;
                OpenAiCompatModel openAiCompatModel8 = openAiCompatModel;
                list6 = list4;
                openAiCompatModel2 = openAiCompatModel8;
                response = (RawResponse) objStream;
                if (response.getStatus() != 400) {
                    z = false;
                } else {
                    if (StringsKt.contains$default((CharSequence) response.getBody(), (CharSequence) "stream_options", false, i, (Object) null)) {
                        stream2 = new OpenAiStream(function3, new C12372(openAiCompatModel2), new AnonymousClass3(openAiCompatModel2));
                        httpSupport2 = HttpSupport.INSTANCE;
                        okHttpClient2 = openAiCompatModel2.http;
                        c12361.L$0 = openAiCompatModel2;
                        c12361.L$1 = system3;
                        c12361.L$2 = list5;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream2;
                        c12361.L$6 = httpSupport2;
                        c12361.L$7 = okHttpClient2;
                        c12361.label = 3;
                        z = false;
                        openAiCompatModel4 = openAiCompatModel2;
                        system5 = system3;
                        objRequest = openAiCompatModel2.request(system3, list5, list6, true, false, c12361);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream3 = stream2;
                        httpSupport3 = httpSupport2;
                        list7 = list5;
                        openAiCompatModel5 = openAiCompatModel4;
                        system6 = system5;
                        okHttpClient3 = okHttpClient2;
                        AnonymousClass4 anonymousClass5 = new AnonymousClass4(stream3);
                        c12361.L$0 = openAiCompatModel5;
                        c12361.L$1 = system6;
                        c12361.L$2 = list7;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream3;
                        c12361.L$6 = null;
                        c12361.L$7 = null;
                        c12361.label = 4;
                        objStream2 = httpSupport3.stream(okHttpClient3, (Request) objRequest, anonymousClass5, c12361);
                        if (objStream2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream4 = stream3;
                        function4 = function3;
                        list8 = list6;
                        openAiCompatModel6 = openAiCompatModel5;
                        function3 = function4;
                        list5 = list7;
                        system4 = system6;
                        openAiCompatModel3 = openAiCompatModel6;
                        list6 = list8;
                        stream = stream4;
                        response = (RawResponse) objStream2;
                        status = response.getStatus();
                        retryAfter = response.getRetryAfter();
                        text = response.getBody();
                        if (200 <= status) {
                            z2 = z;
                        } else {
                            z2 = z;
                        }
                        if (!z2) {
                            if (text.length() > 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (z3) {
                                return stream.finish();
                            }
                            ModelReply reply3 = openAiCompatModel3.parse(text);
                            Iterable $this$filterIsInstanceTo$iv$iv5 = reply3.getParts();
                            destination$iv$iv = new ArrayList();
                            while (r9.hasNext()) {
                                if (element$iv$iv instanceof Part.Text) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                                }
                            }, 30, null);
                            if (p0.length() > 0) {
                                z = true;
                            }
                            if (!z) {
                                p0 = null;
                            }
                            if (p0 != null) {
                                function3.invoke(p0);
                            }
                            return reply3;
                        }
                        if (status == 400) {
                            z4 = true;
                            if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                                c12361.L$0 = function3;
                                str = null;
                                c12361.L$1 = null;
                                c12361.L$2 = null;
                                c12361.L$3 = null;
                                c12361.L$4 = null;
                                c12361.L$5 = null;
                                c12361.label = 5;
                                objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                                if (objComplete == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function5 = function3;
                                ModelReply it3 = (ModelReply) objComplete;
                                Iterable $this$filterIsInstanceTo$iv$iv6 = it3.getParts();
                                destination$iv$iv2 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (element$iv$iv2 instanceof Part.Text) {
                                        destination$iv$iv2.add(element$iv$iv2);
                                    }
                                }
                                p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                                    }
                                }, 30, null);
                                if (p1.length() > 0) {
                                    z5 = z4;
                                } else {
                                    z5 = z;
                                }
                                if (!z5) {
                                    p1 = str;
                                }
                                if (p1 != null) {
                                    function5.invoke(p1);
                                }
                                return objComplete;
                            }
                        }
                        throw openAiCompatModel3.mapError(status, retryAfter, text);
                    }
                    z = false;
                }
                openAiCompatModel3 = openAiCompatModel2;
                system4 = system3;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (200 <= status) {
                    z2 = z;
                } else {
                    z2 = z;
                }
                if (!z2) {
                    if (text.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        return stream.finish();
                    }
                    ModelReply reply4 = openAiCompatModel3.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv7 = reply4.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p0.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        function3.invoke(p0);
                    }
                    return reply4;
                }
                if (status == 400) {
                    z4 = true;
                    if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                        c12361.L$0 = function3;
                        str = null;
                        c12361.L$1 = null;
                        c12361.L$2 = null;
                        c12361.L$3 = null;
                        c12361.L$4 = null;
                        c12361.L$5 = null;
                        c12361.label = 5;
                        objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function5 = function3;
                        ModelReply it4 = (ModelReply) objComplete;
                        Iterable $this$filterIsInstanceTo$iv$iv8 = it4.getParts();
                        destination$iv$iv2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                            }
                        }, 30, null);
                        if (p1.length() > 0) {
                            z5 = z4;
                        } else {
                            z5 = z;
                        }
                        if (!z5) {
                            p1 = str;
                        }
                        if (p1 != null) {
                            function5.invoke(p1);
                        }
                        return objComplete;
                    }
                }
                throw openAiCompatModel3.mapError(status, retryAfter, text);
            case 2:
                OpenAiStream stream6 = (OpenAiStream) c12361.L$5;
                Function1<? super String, Unit> function7 = (Function1) c12361.L$4;
                List<ToolSpec> list11 = (List) c12361.L$3;
                List<Message> list12 = (List) c12361.L$2;
                String system7 = (String) c12361.L$1;
                openAiCompatModel2 = (OpenAiCompatModel) c12361.L$0;
                ResultKt.throwOnFailure($result);
                function3 = function7;
                list6 = list11;
                list5 = list12;
                system3 = system7;
                i = 2;
                stream = stream6;
                objStream = $result;
                response = (RawResponse) objStream;
                if (response.getStatus() != 400) {
                    z = false;
                } else {
                    if (StringsKt.contains$default((CharSequence) response.getBody(), (CharSequence) "stream_options", false, i, (Object) null)) {
                        stream2 = new OpenAiStream(function3, new C12372(openAiCompatModel2), new AnonymousClass3(openAiCompatModel2));
                        httpSupport2 = HttpSupport.INSTANCE;
                        okHttpClient2 = openAiCompatModel2.http;
                        c12361.L$0 = openAiCompatModel2;
                        c12361.L$1 = system3;
                        c12361.L$2 = list5;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream2;
                        c12361.L$6 = httpSupport2;
                        c12361.L$7 = okHttpClient2;
                        c12361.label = 3;
                        z = false;
                        openAiCompatModel4 = openAiCompatModel2;
                        system5 = system3;
                        objRequest = openAiCompatModel2.request(system3, list5, list6, true, false, c12361);
                        if (objRequest == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream3 = stream2;
                        httpSupport3 = httpSupport2;
                        list7 = list5;
                        openAiCompatModel5 = openAiCompatModel4;
                        system6 = system5;
                        okHttpClient3 = okHttpClient2;
                        AnonymousClass4 anonymousClass6 = new AnonymousClass4(stream3);
                        c12361.L$0 = openAiCompatModel5;
                        c12361.L$1 = system6;
                        c12361.L$2 = list7;
                        c12361.L$3 = list6;
                        c12361.L$4 = function3;
                        c12361.L$5 = stream3;
                        c12361.L$6 = null;
                        c12361.L$7 = null;
                        c12361.label = 4;
                        objStream2 = httpSupport3.stream(okHttpClient3, (Request) objRequest, anonymousClass6, c12361);
                        if (objStream2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        stream4 = stream3;
                        function4 = function3;
                        list8 = list6;
                        openAiCompatModel6 = openAiCompatModel5;
                        function3 = function4;
                        list5 = list7;
                        system4 = system6;
                        openAiCompatModel3 = openAiCompatModel6;
                        list6 = list8;
                        stream = stream4;
                        response = (RawResponse) objStream2;
                        status = response.getStatus();
                        retryAfter = response.getRetryAfter();
                        text = response.getBody();
                        if (200 <= status) {
                            z2 = z;
                        } else {
                            z2 = z;
                        }
                        if (!z2) {
                            if (text.length() > 0) {
                                z3 = true;
                            } else {
                                z3 = z;
                            }
                            if (z3) {
                                return stream.finish();
                            }
                            ModelReply reply5 = openAiCompatModel3.parse(text);
                            Iterable $this$filterIsInstanceTo$iv$iv9 = reply5.getParts();
                            destination$iv$iv = new ArrayList();
                            while (r9.hasNext()) {
                                if (element$iv$iv instanceof Part.Text) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                                }
                            }, 30, null);
                            if (p0.length() > 0) {
                                z = true;
                            }
                            if (!z) {
                                p0 = null;
                            }
                            if (p0 != null) {
                                function3.invoke(p0);
                            }
                            return reply5;
                        }
                        if (status == 400) {
                            z4 = true;
                            if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                                c12361.L$0 = function3;
                                str = null;
                                c12361.L$1 = null;
                                c12361.L$2 = null;
                                c12361.L$3 = null;
                                c12361.L$4 = null;
                                c12361.L$5 = null;
                                c12361.label = 5;
                                objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                                if (objComplete == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                function5 = function3;
                                ModelReply it5 = (ModelReply) objComplete;
                                Iterable $this$filterIsInstanceTo$iv$iv10 = it5.getParts();
                                destination$iv$iv2 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (element$iv$iv2 instanceof Part.Text) {
                                        destination$iv$iv2.add(element$iv$iv2);
                                    }
                                }
                                p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                                    }
                                }, 30, null);
                                if (p1.length() > 0) {
                                    z5 = z4;
                                } else {
                                    z5 = z;
                                }
                                if (!z5) {
                                    p1 = str;
                                }
                                if (p1 != null) {
                                    function5.invoke(p1);
                                }
                                return objComplete;
                            }
                        }
                        throw openAiCompatModel3.mapError(status, retryAfter, text);
                    }
                    z = false;
                }
                openAiCompatModel3 = openAiCompatModel2;
                system4 = system3;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (200 <= status) {
                    z2 = z;
                } else {
                    z2 = z;
                }
                if (!z2) {
                    if (text.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        return stream.finish();
                    }
                    ModelReply reply6 = openAiCompatModel3.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv11 = reply6.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p0.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        function3.invoke(p0);
                    }
                    return reply6;
                }
                if (status == 400) {
                    z4 = true;
                    if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                        c12361.L$0 = function3;
                        str = null;
                        c12361.L$1 = null;
                        c12361.L$2 = null;
                        c12361.L$3 = null;
                        c12361.L$4 = null;
                        c12361.L$5 = null;
                        c12361.label = 5;
                        objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function5 = function3;
                        ModelReply it6 = (ModelReply) objComplete;
                        Iterable $this$filterIsInstanceTo$iv$iv12 = it6.getParts();
                        destination$iv$iv2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                            }
                        }, 30, null);
                        if (p1.length() > 0) {
                            z5 = z4;
                        } else {
                            z5 = z;
                        }
                        if (!z5) {
                            p1 = str;
                        }
                        if (p1 != null) {
                            function5.invoke(p1);
                        }
                        return objComplete;
                    }
                }
                throw openAiCompatModel3.mapError(status, retryAfter, text);
            case 3:
                OkHttpClient okHttpClient6 = (OkHttpClient) c12361.L$7;
                httpSupport3 = (HttpSupport) c12361.L$6;
                stream3 = (OpenAiStream) c12361.L$5;
                Function1<? super String, Unit> function8 = (Function1) c12361.L$4;
                List<ToolSpec> list13 = (List) c12361.L$3;
                List<Message> list14 = (List) c12361.L$2;
                String system8 = (String) c12361.L$1;
                OpenAiCompatModel openAiCompatModel9 = (OpenAiCompatModel) c12361.L$0;
                ResultKt.throwOnFailure($result);
                okHttpClient3 = okHttpClient6;
                openAiCompatModel5 = openAiCompatModel9;
                objRequest = $result;
                z = false;
                function3 = function8;
                list7 = list14;
                list6 = list13;
                system6 = system8;
                AnonymousClass4 anonymousClass7 = new AnonymousClass4(stream3);
                c12361.L$0 = openAiCompatModel5;
                c12361.L$1 = system6;
                c12361.L$2 = list7;
                c12361.L$3 = list6;
                c12361.L$4 = function3;
                c12361.L$5 = stream3;
                c12361.L$6 = null;
                c12361.L$7 = null;
                c12361.label = 4;
                objStream2 = httpSupport3.stream(okHttpClient3, (Request) objRequest, anonymousClass7, c12361);
                if (objStream2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stream4 = stream3;
                function4 = function3;
                list8 = list6;
                openAiCompatModel6 = openAiCompatModel5;
                function3 = function4;
                list5 = list7;
                system4 = system6;
                openAiCompatModel3 = openAiCompatModel6;
                list6 = list8;
                stream = stream4;
                response = (RawResponse) objStream2;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (200 <= status) {
                    z2 = z;
                } else {
                    z2 = z;
                }
                if (!z2) {
                    if (text.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        return stream.finish();
                    }
                    ModelReply reply7 = openAiCompatModel3.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv13 = reply7.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p0.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        function3.invoke(p0);
                    }
                    return reply7;
                }
                if (status == 400) {
                    z4 = true;
                    if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                        c12361.L$0 = function3;
                        str = null;
                        c12361.L$1 = null;
                        c12361.L$2 = null;
                        c12361.L$3 = null;
                        c12361.L$4 = null;
                        c12361.L$5 = null;
                        c12361.label = 5;
                        objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function5 = function3;
                        ModelReply it7 = (ModelReply) objComplete;
                        Iterable $this$filterIsInstanceTo$iv$iv14 = it7.getParts();
                        destination$iv$iv2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                            }
                        }, 30, null);
                        if (p1.length() > 0) {
                            z5 = z4;
                        } else {
                            z5 = z;
                        }
                        if (!z5) {
                            p1 = str;
                        }
                        if (p1 != null) {
                            function5.invoke(p1);
                        }
                        return objComplete;
                    }
                }
                throw openAiCompatModel3.mapError(status, retryAfter, text);
            case 4:
                stream4 = (OpenAiStream) c12361.L$5;
                function4 = (Function1) c12361.L$4;
                list8 = (List) c12361.L$3;
                list7 = (List) c12361.L$2;
                system6 = (String) c12361.L$1;
                openAiCompatModel6 = (OpenAiCompatModel) c12361.L$0;
                ResultKt.throwOnFailure($result);
                objStream2 = $result;
                z = false;
                function3 = function4;
                list5 = list7;
                system4 = system6;
                openAiCompatModel3 = openAiCompatModel6;
                list6 = list8;
                stream = stream4;
                response = (RawResponse) objStream2;
                status = response.getStatus();
                retryAfter = response.getRetryAfter();
                text = response.getBody();
                if (200 <= status) {
                    z2 = z;
                } else {
                    z2 = z;
                }
                if (!z2) {
                    if (text.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    if (z3) {
                        return stream.finish();
                    }
                    ModelReply reply8 = openAiCompatModel3.parse(text);
                    Iterable $this$filterIsInstanceTo$iv$iv15 = reply8.getParts();
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        if (element$iv$iv instanceof Part.Text) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OpenAiCompatModel.completeStreaming$lambda$6$lambda$4((Part.Text) obj);
                        }
                    }, 30, null);
                    if (p0.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        p0 = null;
                    }
                    if (p0 != null) {
                        function3.invoke(p0);
                    }
                    return reply8;
                }
                if (status == 400) {
                    z4 = true;
                    if (StringsKt.contains((CharSequence) text, (CharSequence) "stream", true)) {
                        c12361.L$0 = function3;
                        str = null;
                        c12361.L$1 = null;
                        c12361.L$2 = null;
                        c12361.L$3 = null;
                        c12361.L$4 = null;
                        c12361.L$5 = null;
                        c12361.label = 5;
                        objComplete = openAiCompatModel3.complete(system4, list5, list6, c12361);
                        if (objComplete == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function5 = function3;
                        ModelReply it8 = (ModelReply) objComplete;
                        Iterable $this$filterIsInstanceTo$iv$iv16 = it8.getParts();
                        destination$iv$iv2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (element$iv$iv2 instanceof Part.Text) {
                                destination$iv$iv2.add(element$iv$iv2);
                            }
                        }
                        p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                            }
                        }, 30, null);
                        if (p1.length() > 0) {
                            z5 = z4;
                        } else {
                            z5 = z;
                        }
                        if (!z5) {
                            p1 = str;
                        }
                        if (p1 != null) {
                            function5.invoke(p1);
                        }
                        return objComplete;
                    }
                }
                throw openAiCompatModel3.mapError(status, retryAfter, text);
            case 5:
                function5 = (Function1) c12361.L$0;
                ResultKt.throwOnFailure($result);
                z4 = true;
                objComplete = $result;
                str = null;
                z = false;
                ModelReply it9 = (ModelReply) objComplete;
                Iterable $this$filterIsInstanceTo$iv$iv17 = it9.getParts();
                destination$iv$iv2 = new ArrayList();
                while (r10.hasNext()) {
                    if (element$iv$iv2 instanceof Part.Text) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                p1 = CollectionsKt.joinToString$default((List) destination$iv$iv2, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.completeStreaming$lambda$3$lambda$2((Part.Text) obj);
                    }
                }, 30, null);
                if (p1.length() > 0) {
                    z5 = z4;
                } else {
                    z5 = z;
                }
                if (!z5) {
                    p1 = str;
                }
                if (p1 != null) {
                    function5.invoke(p1);
                }
                return objComplete;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$completeStreaming$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C12372 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
        C12372(Object obj) {
            super(1, obj, OpenAiCompatModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/mibot/core/model/Usage;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Usage invoke(JsonElement p0) {
            return ((OpenAiCompatModel) this.receiver).parseUsage(p0);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$completeStreaming$3, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<String, ReasoningVia, Part.Thinking> {
        AnonymousClass3(Object obj) {
            super(2, obj, OpenAiCompatModel.class, "thinking", "thinking(Ljava/lang/String;Lcom/mibot/core/model/ReasoningVia;)Lcom/mibot/core/model/Part$Thinking;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Part.Thinking invoke(String p0, ReasoningVia p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return ((OpenAiCompatModel) this.receiver).thinking(p0, p1);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.OpenAiCompatModel$completeStreaming$4, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass4(Object obj) {
            super(1, obj, OpenAiStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((OpenAiStream) this.receiver).accept(p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$3$lambda$2(Part.Text part) {
        Intrinsics.checkNotNullParameter(part, "part");
        return part.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$6$lambda$4(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    static /* synthetic */ Object request$default(OpenAiCompatModel openAiCompatModel, String str, List list, List list2, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = true;
        }
        return openAiCompatModel.request(str, list, list2, z, z2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object request(String system, List<Message> list, final List<ToolSpec> list2, boolean stream, boolean includeUsage, Continuation<? super Request> continuation) {
        boolean z;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "model", this.model);
        String it = this.reasoningEffort;
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "reasoning_effort", it);
        }
        boolean replayReasoning = !list2.isEmpty();
        JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, "system");
        JsonElementBuildersKt.put(builder$iv2, "content", system);
        List listListOf = CollectionsKt.listOf(builder$iv2.build());
        List<Message> $this$flatMap$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            Iterable list$iv$iv = serialize((Message) element$iv$iv, replayReasoning);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        List<JsonObject> listPlus = CollectionsKt.plus((Collection) listListOf, destination$iv$iv);
        builder$iv.put("messages", new JsonArray(getCapabilities().getPromptCaching() == PromptCaching.Explicit ? withCacheMarks(listPlus) : listPlus));
        if (!list2.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "tools", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.request$lambda$13$lambda$11(list2, this, (JsonArrayBuilder) obj);
                }
            });
        }
        if (stream) {
            z = true;
            JsonElementBuildersKt.put(builder$iv, "stream", Boxing.boxBoolean(true));
            if (includeUsage) {
                JsonElementBuildersKt.putJsonObject(builder$iv, "stream_options", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.request$lambda$13$lambda$12((JsonObjectBuilder) obj);
                    }
                });
            }
        } else {
            z = true;
            JsonElementBuildersKt.put(builder$iv, "stream", Boxing.boxBoolean(false));
        }
        JsonObject payload = builder$iv.build();
        Request.Builder $this$postInference_u24default$iv = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers).header(HttpHeaders.ACCEPT, stream ? "text/event-stream" : "application/json");
        String str = this.apiKey;
        if (!((str == null || str.length() == 0) ? z : false)) {
            $this$postInference_u24default$iv.header(HttpHeaders.AUTHORIZATION, "Bearer " + this.apiKey);
        }
        InferenceProtocol protocol$iv = InferenceProtocol.Chat;
        CoroutineContext context$iv = continuation.getContext();
        if (context$iv.get(TraceCall.INSTANCE) != null || context$iv.get(ModelHttpAttempts.INSTANCE) != null) {
            $this$postInference_u24default$iv.tag(InferenceRequest.class, new InferenceRequest(protocol$iv, payload, protocol$iv.getProvider()));
        }
        return $this$postInference_u24default$iv.post(RequestBody.INSTANCE.create(payload.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$13$lambda$11(List $tools, OpenAiCompatModel this$0, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $tools;
        for (Object element$iv : $this$forEach$iv) {
            ToolSpec it = (ToolSpec) element$iv;
            putJsonArray.add(this$0.toolJson(it));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$13$lambda$12(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "include_usage", (Boolean) true);
        return Unit.INSTANCE;
    }

    private final List<JsonObject> withCacheMarks(List<JsonObject> wire) {
        int iNextIndex;
        ListIterator<JsonObject> listIterator = wire.listIterator(wire.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                JsonObject it = listIterator.previous();
                Set<String> set = MARKABLE_ROLES;
                Object obj = it.get((Object) InterfacesKt.DESCRIBED_ROLE);
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (CollectionsKt.contains(set, jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null) && !(it.get((Object) "content") instanceof JsonNull)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int last = iNextIndex;
        List<JsonObject> $this$mapIndexed$iv = wire;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonObject m = (JsonObject) item$iv$iv;
            if (index$iv$iv == 0 || index$iv$iv == last) {
                m = marked(m);
            }
            destination$iv$iv.add(m);
            index$iv$iv = index$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    private final JsonObject marked(JsonObject m) {
        List listListOf;
        Object obj = (JsonElement) m.get("content");
        if (!(obj instanceof JsonPrimitive)) {
            if (!(obj instanceof JsonArray)) {
                return m;
            }
            Iterable $this$map$iv = (Iterable) obj;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement it = (JsonElement) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.getJsonObject(it));
            }
            listListOf = (List) destination$iv$iv;
        } else {
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
            JsonElementBuildersKt.put(builder$iv, "text", ((JsonPrimitive) obj).getContent());
            listListOf = CollectionsKt.listOf(builder$iv.build());
        }
        List blocks = listListOf;
        if (blocks.isEmpty()) {
            return m;
        }
        List withMark = CollectionsKt.plus((Collection<? extends JsonObject>) CollectionsKt.dropLast(blocks, 1), new JsonObject(MapsKt.plus((Map) CollectionsKt.last(blocks), TuplesKt.to("cache_control", EPHEMERAL))));
        return new JsonObject(MapsKt.plus(m, TuplesKt.to("content", new JsonArray(withMark))));
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        return ModelHttp.INSTANCE.openAiError(status, retryAfter, body, this.model);
    }

    private final JsonObject toolJson(final ToolSpec t) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
        JsonElementBuildersKt.putJsonObject(builder$iv, "function", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.toolJson$lambda$20$lambda$19(t, this, (JsonObjectBuilder) obj);
            }
        });
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolJson$lambda$20$lambda$19(ToolSpec $t, OpenAiCompatModel this$0, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, $t.getName());
        JsonElementBuildersKt.put(putJsonObject, "description", $t.getDescription());
        try {
            putJsonObject.put("parameters", this$0.json.parseToJsonElement($t.getParametersJsonSchema()));
            return Unit.INSTANCE;
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + $t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    private final List<JsonObject> serialize(Message m, boolean replayReasoning) {
        boolean z;
        if (m.getRole() == Role.Assistant) {
            return CollectionsKt.listOf(assistantJson(m, replayReasoning));
        }
        List out = new ArrayList();
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.ToolResult) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            Part.ToolResult r = (Part.ToolResult) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, "tool");
            JsonElementBuildersKt.put(builder$iv, "tool_call_id", r.getCallId());
            JsonElementBuildersKt.put(builder$iv, "content", r.getContent());
            out.add(builder$iv.build());
        }
        Iterable $this$forEach$iv2 = m.getParts();
        Iterable $this$filter$iv = $this$forEach$iv2;
        Collection destination$iv$iv2 = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv2 = it.next();
            Part it2 = (Part) element$iv$iv2;
            if (!(it2 instanceof Part.Text) && !(it2 instanceof Part.Image)) {
                z2 = false;
            }
            if (z2) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        final List rest = (List) destination$iv$iv2;
        if (!rest.isEmpty()) {
            String role = m.getRole() == Role.System ? "system" : "user";
            List $this$any$iv = rest;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        if (((Part) element$iv2) instanceof Part.Image) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            boolean hasImage = z && getCapabilities().getVision();
            List list = out;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, role);
            if (!hasImage) {
                JsonElementBuildersKt.put(builder$iv2, "content", CollectionsKt.joinToString$default(rest, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.serialize$lambda$30$lambda$25(this.f$0, (Part) obj);
                    }
                }, 30, null));
            } else {
                JsonElementBuildersKt.putJsonArray(builder$iv2, "content", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.serialize$lambda$30$lambda$29(rest, this, (JsonArrayBuilder) obj);
                    }
                });
            }
            list.add(builder$iv2.build());
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence serialize$lambda$30$lambda$25(OpenAiCompatModel this$0, Part it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.textOf(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$30$lambda$29(List $rest, OpenAiCompatModel this$0, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $rest;
        for (Object element$iv : $this$forEach$iv) {
            final Part p = (Part) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            if (p instanceof Part.Image) {
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "image_url");
                JsonElementBuildersKt.putJsonObject(builder$iv, "image_url", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OpenAiCompatModel.serialize$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(p, (JsonObjectBuilder) obj);
                    }
                });
            } else {
                JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                JsonElementBuildersKt.put(builder$iv, "text", this$0.textOf(p));
            }
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serialize$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26(Part $p, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ImagesContract.URL, "data:" + ((Part.Image) $p).getMime() + ";base64," + ((Part.Image) $p).getPngBase64());
        return Unit.INSTANCE;
    }

    private final String textOf(Part p) {
        if (p instanceof Part.Text) {
            return ((Part.Text) p).getText();
        }
        return p instanceof Part.Image ? ResponsesModel.IMAGE_OMITTED : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Part.Thinking thinking(String text, ReasoningVia via) {
        return new Part.Thinking(text, via.tag(this.endpoint));
    }

    private final Pair<String, ReasoningVia> replayable(Message m) {
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.Thinking) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable parts = (List) destination$iv$iv;
        Iterable $this$mapNotNull$iv = parts;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part.Thinking p = (Part.Thinking) element$iv$iv$iv;
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            ReasoningVia it = ReasoningVia.INSTANCE.of(p.getOpaque(), this.endpoint);
            Pair pair = it != null ? TuplesKt.to(p.getText(), it) : null;
            if (pair != null) {
                destination$iv$iv2.add(pair);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
        }
        List own = (List) destination$iv$iv2;
        if (!own.isEmpty()) {
            return TuplesKt.to(CollectionsKt.joinToString$default(own, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.replayable$lambda$33((Pair) obj);
                }
            }, 30, null), ((Pair) CollectionsKt.first(own)).getSecond());
        }
        ReasoningVia declared = this.declaredVia;
        if (declared == null) {
            return null;
        }
        Iterable $this$filter$iv = parts;
        Collection destination$iv$iv3 = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv2 = it2.next();
            if (((Part.Thinking) element$iv$iv2).getOpaque() == null) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        String untagged = CollectionsKt.joinToString$default((List) destination$iv$iv3, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.replayable$lambda$35((Part.Thinking) obj);
            }
        }, 30, null);
        if (untagged.length() == 0) {
            return null;
        }
        return TuplesKt.to(untagged, declared);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replayable$lambda$33(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (CharSequence) it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replayable$lambda$35(Part.Thinking it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final JsonObject assistantJson(Message m, boolean replayReasoning) {
        ReasoningVia second;
        String it;
        Iterable $this$filterIsInstance$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstance$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final String text = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$36((Part.Text) obj);
            }
        }, 30, null);
        Iterable $this$filterIsInstance$iv2 = m.getParts();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterIsInstance$iv2) {
            if (element$iv$iv2 instanceof Part.ToolCall) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        final List calls = (List) destination$iv$iv2;
        final Pair<String, ReasoningVia> pairReplayable = replayReasoning ? replayable(m) : null;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, InterfacesKt.DESCRIBED_ROLE, "assistant");
        if ((pairReplayable != null ? pairReplayable.getSecond() : null) != ReasoningVia.ThinkingChunks) {
            if (!(text.length() == 0) || calls.isEmpty()) {
                JsonElementBuildersKt.put(builder$iv, "content", text);
            } else {
                builder$iv.put("content", JsonNull.INSTANCE);
            }
        } else {
            JsonElementBuildersKt.putJsonArray(builder$iv, "content", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$47$lambda$41(text, pairReplayable, (JsonArrayBuilder) obj);
                }
            });
        }
        if (pairReplayable != null && (second = pairReplayable.getSecond()) != null && (it = second.getField()) != null) {
            JsonElementBuildersKt.put(builder$iv, it, pairReplayable.getFirst());
        }
        if (!calls.isEmpty()) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "tool_calls", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$47$lambda$46(calls, (JsonArrayBuilder) obj);
                }
            });
        }
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assistantJson$lambda$36(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$41(final String $text, final Pair $replay, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$47$lambda$41$lambda$39($replay, (JsonObjectBuilder) obj);
            }
        });
        if ($text.length() > 0) {
            JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$47$lambda$41$lambda$40($text, (JsonObjectBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$41$lambda$39(final Pair $replay, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "thinking");
        JsonElementBuildersKt.putJsonArray(addJsonObject, "thinking", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$47$lambda$41$lambda$39$lambda$38($replay, (JsonArrayBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$41$lambda$39$lambda$38(final Pair $replay, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.addJsonObject(putJsonArray, new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiCompatModel.assistantJson$lambda$47$lambda$41$lambda$39$lambda$38$lambda$37($replay, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$41$lambda$39$lambda$38$lambda$37(Pair $replay, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
        JsonElementBuildersKt.put(addJsonObject, "text", (String) $replay.getFirst());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$41$lambda$40(String $text, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
        JsonElementBuildersKt.put(addJsonObject, "text", $text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$46(List $calls, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $calls;
        for (Object element$iv : $this$forEach$iv) {
            final Part.ToolCall c = (Part.ToolCall) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "id", c.getId());
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "function");
            JsonElementBuildersKt.putJsonObject(builder$iv, "function", new Function1() { // from class: com.mibot.core.model.OpenAiCompatModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OpenAiCompatModel.assistantJson$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(c, (JsonObjectBuilder) obj);
                }
            });
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assistantJson$lambda$47$lambda$46$lambda$45$lambda$44$lambda$43(Part.ToolCall $c, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HintConstants.AUTOFILL_HINT_NAME, $c.getName());
        JsonElementBuildersKt.put(putJsonObject, "arguments", $c.getArgsJson());
        return Unit.INSTANCE;
    }

    private final boolean looksLikeEvents(String body) {
        String head = StringsKt.trimStart((CharSequence) body).toString();
        return StringsKt.startsWith$default(head, "data:", false, 2, (Object) null) || StringsKt.startsWith$default(head, "event:", false, 2, (Object) null);
    }

    private final List<String> eventsOf(String body) {
        List out = new ArrayList();
        List data = new ArrayList();
        for (Object element$iv : StringsKt.lineSequence(body)) {
            String line = (String) element$iv;
            if (line.length() == 0) {
                eventsOf$dispatch(data, out);
            } else if (StringsKt.startsWith$default(line, "data:", false, 2, (Object) null)) {
                data.add(StringsKt.removePrefix(StringsKt.removePrefix(line, (CharSequence) "data:"), (CharSequence) StringUtils.SPACE));
            }
        }
        eventsOf$dispatch(data, out);
        if (!Intrinsics.areEqual(CollectionsKt.lastOrNull(out), STREAM_DONE)) {
            out.add(STREAM_DONE);
        }
        return out;
    }

    private static final void eventsOf$dispatch(List<String> list, List<String> list2) {
        if (!list.isEmpty()) {
            list2.add(CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null));
            list.clear();
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0226 A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x023d A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0248 A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0252 A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0263 A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0266 A[Catch: Exception -> 0x0293, ModelError -> 0x02ab, TryCatch #2 {ModelError -> 0x02ab, Exception -> 0x0293, blocks: (B:3:0x0004, B:5:0x001b, B:7:0x0021, B:9:0x002b, B:11:0x0031, B:13:0x003b, B:15:0x0041, B:16:0x0056, B:18:0x005c, B:20:0x0072, B:23:0x0078, B:25:0x007e, B:33:0x0095, B:39:0x00a4, B:40:0x00bb, B:42:0x00c7, B:47:0x00e1, B:49:0x00e7, B:50:0x00f7, B:55:0x0108, B:69:0x0145, B:71:0x014d, B:74:0x0153, B:75:0x015a, B:77:0x0160, B:79:0x01b2, B:81:0x01b8, B:83:0x01be, B:89:0x01d2, B:91:0x01ea, B:93:0x01f4, B:96:0x01fa, B:99:0x0202, B:100:0x0206, B:102:0x020a, B:112:0x0226, B:132:0x0268, B:105:0x0213, B:108:0x021c, B:109:0x021f, B:113:0x0229, B:116:0x0232, B:117:0x0235, B:119:0x023d, B:130:0x0263, B:131:0x0266, B:122:0x0248, B:123:0x024c, B:125:0x0252, B:56:0x0118, B:58:0x011c, B:60:0x0125, B:68:0x0139, B:134:0x0281, B:135:0x0289, B:136:0x028a, B:137:0x0292), top: B:146:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:? A[LOOP:2: B:123:0x024c->B:157:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModelReply parse(String text) throws ModelError {
        JsonArray jsonArray;
        JsonElement jsonElement;
        JsonObject choice;
        JsonObject msg;
        Pair pair;
        String it;
        List $this$any$iv;
        Iterator it2;
        boolean z;
        Object element$iv;
        StopReason stop;
        String it3;
        JsonPrimitive jsonPrimitive;
        String it4;
        try {
            JsonObject root = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            JsonElement jsonElement2 = (JsonElement) root.get((Object) "choices");
            if (jsonElement2 == null || (jsonArray = JsonElementKt.getJsonArray(jsonElement2)) == null || (jsonElement = (JsonElement) CollectionsKt.firstOrNull((List) jsonArray)) == null || (choice = JsonElementKt.getJsonObject(jsonElement)) == null) {
                throw new ModelError.BadResponse("缺少 choices", null, 2, null);
            }
            JsonElement jsonElement3 = (JsonElement) choice.get((Object) "message");
            if (jsonElement3 == null || (msg = JsonElementKt.getJsonObject(jsonElement3)) == null) {
                throw new ModelError.BadResponse("缺少 message", null, 2, null);
            }
            List parts = new ArrayList();
            Iterator<T> it5 = ReasoningVia.INSTANCE.getFields().iterator();
            do {
                if (!it5.hasNext()) {
                    pair = null;
                    break;
                }
                ReasoningVia via = (ReasoningVia) it5.next();
                String field = via.getField();
                Intrinsics.checkNotNull(field);
                Object obj = msg.get((Object) field);
                JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive2 == null || (it4 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                    pair = null;
                } else {
                    if (!(it4.length() > 0)) {
                        it4 = null;
                    }
                    if (it4 != null) {
                        pair = TuplesKt.to(it4, via);
                    } else {
                        pair = null;
                    }
                }
            } while (pair == null);
            if (pair != null) {
                String t = (String) pair.component1();
                parts.add(thinking(t, (ReasoningVia) pair.component2()));
            }
            JsonElement content = (JsonElement) msg.get((Object) "content");
            if (content instanceof JsonArray) {
                ContentChunks chunks = ContentChunks.INSTANCE.of((JsonArray) content);
                if ((chunks.getThinking().length() > 0) && parts.isEmpty()) {
                    parts.add(thinking(chunks.getThinking(), ReasoningVia.ThinkingChunks));
                }
                if (chunks.getText().length() > 0) {
                    parts.add(new Part.Text(chunks.getText()));
                }
            } else if ((content instanceof JsonPrimitive) && (it = JsonElementKt.getContentOrNull((JsonPrimitive) content)) != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it != null) {
                    parts.add(new Part.Text(it));
                }
            }
            Object obj2 = msg.get((Object) "tool_calls");
            Iterable iterable = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (iterable != null) {
                Iterable $this$forEach$iv = iterable;
                for (Object element$iv2 : $this$forEach$iv) {
                    JsonElement el = (JsonElement) element$iv2;
                    JsonObject c = JsonElementKt.getJsonObject(el);
                    Object obj3 = c.get((Object) "function");
                    Intrinsics.checkNotNull(obj3);
                    JsonObject fn = JsonElementKt.getJsonObject((JsonElement) obj3);
                    List list = parts;
                    Object obj4 = c.get((Object) "id");
                    Intrinsics.checkNotNull(obj4);
                    String content2 = JsonElementKt.getJsonPrimitive((JsonElement) obj4).getContent();
                    Object obj5 = fn.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                    Intrinsics.checkNotNull(obj5);
                    String content3 = JsonElementKt.getJsonPrimitive((JsonElement) obj5).getContent();
                    JsonElement jsonElement4 = (JsonElement) fn.get((Object) "arguments");
                    if (jsonElement4 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement4)) == null || (it3 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                        it3 = "{}";
                    } else {
                        if (StringsKt.isBlank(it3)) {
                            it3 = null;
                        }
                        if (it3 == null) {
                            it3 = "{}";
                        }
                    }
                    list.add(new Part.ToolCall(content2, content3, it3, (String) null, 8, (DefaultConstructorMarker) null));
                }
            }
            Object obj6 = choice.get((Object) "finish_reason");
            JsonPrimitive jsonPrimitive3 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            String contentOrNull = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
            if (contentOrNull != null) {
                switch (contentOrNull.hashCode()) {
                    case -1106363674:
                        if (contentOrNull.equals("length")) {
                            stop = StopReason.MaxTokens;
                        } else {
                            $this$any$iv = parts;
                            if (($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                stop = StopReason.ToolUse;
                            } else {
                                stop = StopReason.Other;
                            }
                        }
                        break;
                    case -25949074:
                        if (contentOrNull.equals("tool_calls")) {
                            stop = StopReason.ToolUse;
                        } else {
                            $this$any$iv = parts;
                            if ($this$any$iv instanceof Collection) {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (z) {
                                stop = StopReason.ToolUse;
                            } else {
                                stop = StopReason.Other;
                            }
                        }
                        break;
                    case 3540994:
                        if (contentOrNull.equals("stop")) {
                            stop = StopReason.EndTurn;
                        } else {
                            $this$any$iv = parts;
                            if ($this$any$iv instanceof Collection) {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (z) {
                                stop = StopReason.ToolUse;
                            } else {
                                stop = StopReason.Other;
                            }
                        }
                        break;
                    case 2053138021:
                        if (contentOrNull.equals("function_call")) {
                            stop = StopReason.ToolUse;
                        } else {
                            $this$any$iv = parts;
                            if ($this$any$iv instanceof Collection) {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            } else {
                                it2 = $this$any$iv.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        element$iv = it2.next();
                                        if (((Part) element$iv) instanceof Part.ToolCall) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (z) {
                                stop = StopReason.ToolUse;
                            } else {
                                stop = StopReason.Other;
                            }
                        }
                        break;
                    default:
                        $this$any$iv = parts;
                        if ($this$any$iv instanceof Collection) {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    element$iv = it2.next();
                                    if (((Part) element$iv) instanceof Part.ToolCall) {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        } else {
                            it2 = $this$any$iv.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    element$iv = it2.next();
                                    if (((Part) element$iv) instanceof Part.ToolCall) {
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                            }
                        }
                        if (z) {
                            stop = StopReason.ToolUse;
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                }
            } else {
                $this$any$iv = parts;
                if ($this$any$iv instanceof Collection) {
                    it2 = $this$any$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            if (((Part) element$iv) instanceof Part.ToolCall) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                } else {
                    it2 = $this$any$iv.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            element$iv = it2.next();
                            if (((Part) element$iv) instanceof Part.ToolCall) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                if (z) {
                    stop = StopReason.ToolUse;
                } else {
                    stop = StopReason.Other;
                }
            }
            return LeakedToolMarkup.INSTANCE.repair(new ModelReply(parts, stop, parseUsage((JsonElement) root.get((Object) "usage"))));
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
        int inT;
        JsonObject u = el instanceof JsonObject ? (JsonObject) el : null;
        if (u == null) {
            return null;
        }
        Integer hit = parseUsage$int(u, "prompt_cache_hit_tokens");
        Integer miss = parseUsage$int(u, "prompt_cache_miss_tokens");
        Integer usage$int = parseUsage$int(u, "prompt_tokens");
        if (usage$int != null) {
            inT = usage$int.intValue();
        } else {
            if (hit == null || miss == null) {
                return null;
            }
            inT = hit.intValue() + miss.intValue();
        }
        Integer usage$int2 = parseUsage$int(u, "completion_tokens");
        int outT = usage$int2 != null ? usage$int2.intValue() : 0;
        Object obj = u.get((Object) "prompt_tokens_details");
        Integer usage$int3 = parseUsage$int(obj instanceof JsonObject ? (JsonObject) obj : null, "cached_tokens");
        int cached = RangesKt.coerceAtMost(Math.max(usage$int3 != null ? usage$int3.intValue() : 0, hit != null ? hit.intValue() : 0), inT);
        Object obj2 = u.get((Object) "completion_tokens_details");
        Integer usage$int4 = parseUsage$int(obj2 instanceof JsonObject ? (JsonObject) obj2 : null, "reasoning_tokens");
        int reasoning = RangesKt.coerceIn(usage$int4 != null ? usage$int4.intValue() : 0, 0, outT);
        return new Usage(inT, outT, cached, reasoning);
    }

    private static final Integer parseUsage$int(JsonObject o, String k) {
        JsonElement jsonElement = o != null ? (JsonElement) o.get((Object) k) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }
}
