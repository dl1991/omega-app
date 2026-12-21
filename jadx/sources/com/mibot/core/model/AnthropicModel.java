package com.mibot.core.model;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import androidx.webkit.ProxyConfig;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.trace.TraceCall;
import com.mibot.core.uistate.InterfacesKt;
import com.mibot.core.uistate.UiStates;
import com.mibot.core.usage.ModelHttpAttempts;
import com.mibot.core.verify.Verifier;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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

/* JADX INFO: compiled from: AnthropicModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0010H\u0096@¢\u0006\u0002\u0010'JF\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020+0*H\u0096@¢\u0006\u0002\u0010,J:\u0010-\u001a\u00020.2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\u001c\u0010/\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020.00\u0012\u0006\u0012\u0004\u0018\u0001010*H\u0082@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0002J:\u00107\u001a\u0002082\u0006\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00102\u0006\u00109\u001a\u000204H\u0082@¢\u0006\u0002\u0010:J\"\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u00032\u0006\u0010?\u001a\u00020\u0003H\u0002J\u0018\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020&2\u0006\u0010B\u001a\u000204H\u0002J\u0016\u0010C\u001a\u00020D2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0010H\u0002J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010F\u001a\u00020$H\u0002J\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010F\u001a\u00020$H\u0002J\u0010\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020\u0003H\u0002J\u0014\u0010J\u001a\u0004\u0018\u00010K2\b\u0010L\u001a\u0004\u0018\u00010MH\u0002R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/mibot/core/model/AnthropicModel;", "Lcom/mibot/core/model/StreamingChatModel;", "baseUrl", "", "apiKey", "model", "capabilities", "Lcom/mibot/core/model/Capabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "maxTokens", "", "headers", "", "reasoningEffort", "thinkingTypes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/model/Capabilities;Lokhttp3/OkHttpClient;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;Ljava/util/List;)V", "getCapabilities", "()Lcom/mibot/core/model/Capabilities;", HintConstants.AUTOFILL_HINT_NAME, "getName", "()Ljava/lang/String;", "endpoint", "thinkingType", "json", "Lkotlinx/serialization/json/Json;", "ephemeral", "Lkotlinx/serialization/json/JsonObject;", "staleThinking", "", "complete", "Lcom/mibot/core/model/ModelReply;", "system", "messages", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "completeStreaming", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropStaleThinking", "Lcom/mibot/core/model/RawResponse;", "send", "Lkotlin/coroutines/Continuation;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replays", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/mibot/core/model/Part$Thinking;", "request", "Lokhttp3/Request;", "stream", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapError", "Lcom/mibot/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "retryAfter", ChatSearchUnits.BODY, "toolJson", "t", "last", "buildMessages", "Lkotlinx/serialization/json/JsonArray;", "userBlocks", "m", "assistantBlocks", "parse", "text", "parseUsage", "Lcom/mibot/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnthropicModel implements StreamingChatModel {
    private final String apiKey;
    private final Capabilities capabilities;
    private final String endpoint;
    private final JsonObject ephemeral;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final int maxTokens;
    private final String model;
    private final String reasoningEffort;
    private final Set<String> staleThinking;
    private final String thinkingType;
    private final List<String> thinkingTypes;

    /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$complete$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {0}, l = {70}, m = "complete", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnthropicModel.this.complete(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$completeStreaming$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {0, 0, 0}, l = {82}, m = "completeStreaming", n = {"this", "onText", "stream"}, s = {"L$0", "L$1", "L$2"})
    static final class C12271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12271(Continuation<? super C12271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnthropicModel.this.completeStreaming(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$dropStaleThinking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.AnthropicModel", f = "AnthropicModel.kt", i = {0, 0, 0}, l = {100, 102}, m = "dropStaleThinking", n = {"this", "send", "sent"}, s = {"L$0", "L$1", "L$2"})
    static final class C12291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12291(Continuation<? super C12291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnthropicModel.this.dropStaleThinking(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    public AnthropicModel(String baseUrl, String apiKey, String model, Capabilities capabilities, OkHttpClient http, Integer maxTokens, Map<String, String> headers, String reasoningEffort, List<String> list) {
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
        this.reasoningEffort = reasoningEffort;
        this.thinkingTypes = list;
        this.endpoint = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/v1/messages";
        String str = this.reasoningEffort;
        String str2 = str == null ? null : Intrinsics.areEqual(str, VoiceRole.NONE) ? UiStates.DISABLED : "adaptive";
        if (str2 != null) {
            String it = str2;
            str2 = this.thinkingTypes == null || this.thinkingTypes.contains(it) ? str2 : null;
        }
        this.thinkingType = str2;
        this.maxTokens = maxTokens != null ? maxTokens.intValue() : Intrinsics.areEqual(this.thinkingType, "adaptive") ? 16000 : 4096;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnthropicModel.json$lambda$1((JsonBuilder) obj);
            }
        }, 1, null);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "ephemeral");
        this.ephemeral = builder$iv.build();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.staleThinking = keySetViewNewKeySet;
    }

    public /* synthetic */ AnthropicModel(String str, String str2, String str3, Capabilities capabilities, OkHttpClient okHttpClient, Integer num, Map map, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "https://api.anthropic.com" : str, str2, str3, capabilities, okHttpClient, (i & 32) != 0 ? null : num, (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : list);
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
    public static final Unit json$lambda$1(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/model/RawResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.AnthropicModel$complete$2", f = "AnthropicModel.kt", i = {}, l = {71, 71}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AnthropicModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RawResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            HttpSupport httpSupport;
            OkHttpClient okHttpClient;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpSupport httpSupport2 = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient2 = AnthropicModel.this.http;
                    this.L$0 = httpSupport2;
                    this.L$1 = okHttpClient2;
                    this.label = 1;
                    Object objRequest = AnthropicModel.this.request(this.$system, this.$messages, this.$tools, false, this);
                    if (objRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRequest;
                    httpSupport = httpSupport2;
                    okHttpClient = okHttpClient2;
                    break;
                    break;
                case 1:
                    OkHttpClient okHttpClient3 = (OkHttpClient) this.L$1;
                    HttpSupport httpSupport3 = (HttpSupport) this.L$0;
                    ResultKt.throwOnFailure($result);
                    httpSupport = httpSupport3;
                    okHttpClient = okHttpClient3;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            Object $result2 = httpSupport.execute(okHttpClient, (Request) $result, this);
            if ($result2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return $result2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.mibot.core.model.ChatModel
    public Object complete(String system, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) throws ModelError {
        AnonymousClass1 anonymousClass1;
        AnthropicModel anthropicModel;
        Object objDropStaleThinking;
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
                anthropicModel = this;
                AnonymousClass2 anonymousClass2 = anthropicModel.new AnonymousClass2(system, list, list2, null);
                anonymousClass1.L$0 = anthropicModel;
                anonymousClass1.label = 1;
                objDropStaleThinking = anthropicModel.dropStaleThinking(list, anonymousClass2, anonymousClass1);
                if (objDropStaleThinking == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                AnthropicModel anthropicModel2 = (AnthropicModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anthropicModel = anthropicModel2;
                objDropStaleThinking = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse rawResponse = (RawResponse) objDropStaleThinking;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String text = rawResponse.getBody();
        if (!(200 <= status && status < 300)) {
            throw anthropicModel.mapError(status, retryAfter, text);
        }
        return anthropicModel.parse(text);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.model.StreamingChatModel
    public Object completeStreaming(String system, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws ModelError {
        C12271 c12271;
        AnthropicModel anthropicModel;
        Function1<? super String, Unit> function2;
        boolean z;
        Object objDropStaleThinking;
        AnthropicStream stream;
        if (continuation instanceof C12271) {
            c12271 = (C12271) continuation;
            if ((c12271.label & Integer.MIN_VALUE) != 0) {
                c12271.label -= Integer.MIN_VALUE;
            } else {
                c12271 = new C12271(continuation);
            }
        } else {
            c12271 = new C12271(continuation);
        }
        Object $result = c12271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12271.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                anthropicModel = this;
                function2 = function1;
                AnthropicStream stream2 = new AnthropicStream(anthropicModel.endpoint, function2, new AnthropicModel$completeStreaming$stream$1(anthropicModel));
                C12282 c12282 = anthropicModel.new C12282(system, list, list2, stream2, null);
                c12271.L$0 = anthropicModel;
                c12271.L$1 = function2;
                c12271.L$2 = stream2;
                z = true;
                c12271.label = 1;
                objDropStaleThinking = anthropicModel.dropStaleThinking(list, c12282, c12271);
                if (objDropStaleThinking == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stream = stream2;
                break;
                break;
            case 1:
                stream = (AnthropicStream) c12271.L$2;
                Function1<? super String, Unit> function3 = (Function1) c12271.L$1;
                anthropicModel = (AnthropicModel) c12271.L$0;
                ResultKt.throwOnFailure($result);
                function2 = function3;
                z = true;
                objDropStaleThinking = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse rawResponse = (RawResponse) objDropStaleThinking;
        int status = rawResponse.getStatus();
        String retryAfter = rawResponse.getRetryAfter();
        String text = rawResponse.getBody();
        if (!((200 > status || status >= 300) ? false : z)) {
            throw anthropicModel.mapError(status, retryAfter, text);
        }
        if (text.length() > 0 ? z : false) {
            ModelReply reply = anthropicModel.parse(text);
            Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (element$iv$iv instanceof Part.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            String p0 = CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnthropicModel.completeStreaming$lambda$4$lambda$3((Part.Text) obj);
                }
            }, 30, null);
            if (!(p0.length() > 0 ? z : false)) {
                p0 = null;
            }
            if (p0 != null) {
                function2.invoke(p0);
            }
            return reply;
        }
        return stream.finish();
    }

    /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$completeStreaming$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnthropicModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/model/RawResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.model.AnthropicModel$completeStreaming$2", f = "AnthropicModel.kt", i = {}, l = {83, 83}, m = "invokeSuspend", n = {}, s = {})
    static final class C12282 extends SuspendLambda implements Function1<Continuation<? super RawResponse>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ AnthropicStream $stream;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12282(String str, List<Message> list, List<ToolSpec> list2, AnthropicStream anthropicStream, Continuation<? super C12282> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
            this.$stream = anthropicStream;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AnthropicModel.this.new C12282(this.$system, this.$messages, this.$tools, this.$stream, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super RawResponse> continuation) {
            return ((C12282) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.core.model.AnthropicModel$completeStreaming$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AnthropicModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
            AnonymousClass1(Object obj) {
                super(1, obj, AnthropicStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                return Boolean.valueOf(((AnthropicStream) this.receiver).accept(p0));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws ModelError.Proxy {
            HttpSupport httpSupport;
            OkHttpClient okHttpClient;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpSupport httpSupport2 = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient2 = AnthropicModel.this.http;
                    this.L$0 = httpSupport2;
                    this.L$1 = okHttpClient2;
                    this.label = 1;
                    Object objRequest = AnthropicModel.this.request(this.$system, this.$messages, this.$tools, true, this);
                    if (objRequest == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objRequest;
                    httpSupport = httpSupport2;
                    okHttpClient = okHttpClient2;
                    break;
                    break;
                case 1:
                    OkHttpClient okHttpClient3 = (OkHttpClient) this.L$1;
                    HttpSupport httpSupport3 = (HttpSupport) this.L$0;
                    ResultKt.throwOnFailure($result);
                    httpSupport = httpSupport3;
                    okHttpClient = okHttpClient3;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            Object $result2 = httpSupport.stream(okHttpClient, (Request) $result, new AnonymousClass1(this.$stream), this);
            if ($result2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return $result2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeStreaming$lambda$4$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object dropStaleThinking(List<Message> list, Function1<? super Continuation<? super RawResponse>, ? extends Object> function1, Continuation<? super RawResponse> continuation) {
        C12291 c12291;
        AnthropicModel anthropicModel;
        Function1<? super Continuation<? super RawResponse>, ? extends Object> function2;
        List sent;
        Object objInvoke;
        if (continuation instanceof C12291) {
            c12291 = (C12291) continuation;
            if ((c12291.label & Integer.MIN_VALUE) != 0) {
                c12291.label -= Integer.MIN_VALUE;
            } else {
                c12291 = new C12291(continuation);
            }
        } else {
            c12291 = new C12291(continuation);
        }
        Object $result = c12291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c12291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                anthropicModel = this;
                function2 = function1;
                List<Message> $this$filterTo$iv$iv = list;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    Message it = (Message) element$iv$iv;
                    if (it.getRole() == Role.Assistant) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                Iterable<Message> $this$flatMapTo$iv$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList();
                for (Message it2 : $this$flatMapTo$iv$iv) {
                    Iterable list$iv$iv = it2.getParts();
                    CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
                }
                Iterable $this$filterIsInstanceTo$iv$iv = (List) destination$iv$iv2;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv2 : $this$filterIsInstanceTo$iv$iv) {
                    if (element$iv$iv2 instanceof Part.Thinking) {
                        destination$iv$iv3.add(element$iv$iv2);
                    }
                }
                Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv3;
                Collection destination$iv$iv4 = new ArrayList();
                for (Object element$iv$iv3 : $this$filterTo$iv$iv2) {
                    Part.Thinking p0 = (Part.Thinking) element$iv$iv3;
                    if (anthropicModel.replays(p0)) {
                        destination$iv$iv4.add(element$iv$iv3);
                    }
                }
                Iterable<Part.Thinking> $this$forEach$iv$iv$iv = (List) destination$iv$iv4;
                Collection destination$iv$iv5 = new ArrayList();
                for (Part.Thinking it3 : $this$forEach$iv$iv$iv) {
                    String opaque = it3.getOpaque();
                    if (opaque != null) {
                        destination$iv$iv5.add(opaque);
                    }
                }
                sent = (List) destination$iv$iv5;
                c12291.L$0 = anthropicModel;
                c12291.L$1 = function2;
                c12291.L$2 = sent;
                c12291.label = 1;
                objInvoke = function2.invoke(c12291);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                sent = (List) c12291.L$2;
                function2 = (Function1) c12291.L$1;
                anthropicModel = (AnthropicModel) c12291.L$0;
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RawResponse first = (RawResponse) objInvoke;
        if (first.getStatus() != 400 || !StringsKt.contains$default((CharSequence) first.getBody(), (CharSequence) "bound to a different conversation", false, 2, (Object) null) || !anthropicModel.staleThinking.addAll(sent)) {
            return first;
        }
        c12291.L$0 = null;
        c12291.L$1 = null;
        c12291.L$2 = null;
        c12291.label = 2;
        Object objInvoke2 = function2.invoke(c12291);
        return objInvoke2 == coroutine_suspended ? coroutine_suspended : objInvoke2;
    }

    private final boolean replays(Part.Thinking p) {
        String opaque = p.getOpaque();
        return (opaque == null || Intrinsics.areEqual(this.thinkingType, UiStates.DISABLED) || this.staleThinking.contains(opaque) || SignedThinking.INSTANCE.block(p, this.endpoint) == null) ? false : true;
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
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Message m = (Message) item$iv$iv;
            Iterable $this$filterIsInstance$iv = m.getParts();
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filterIsInstance$iv) {
                Iterable $this$map$iv2 = $this$map$iv;
                if (element$iv$iv2 instanceof Part.Text) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
                $this$map$iv = $this$map$iv2;
            }
            destination$iv$iv2.add(CollectionsKt.joinToString$default((List) destination$iv$iv3, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnthropicModel.request$lambda$11$lambda$10((Part.Text) obj);
                }
            }, 30, null));
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv2 = CollectionsKt.plus((Collection) listListOf, destination$iv$iv2);
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            String it2 = (String) element$iv$iv3;
            if (it2.length() > 0) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        String systemText = CollectionsKt.joinToString$default((List) destination$iv$iv4, "\n\n", null, null, 0, null, null, 62, null);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "model", this.model);
        JsonElementBuildersKt.put(builder$iv, "max_tokens", Boxing.boxInt(this.maxTokens));
        if (stream) {
            JsonElementBuildersKt.put(builder$iv, "stream", Boxing.boxBoolean(true));
        }
        if (!StringsKt.isBlank(systemText)) {
            JsonArrayBuilder builder$iv2 = new JsonArrayBuilder();
            JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv3, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
            JsonElementBuildersKt.put(builder$iv3, "text", systemText);
            builder$iv3.put("cache_control", this.ephemeral);
            builder$iv2.add(builder$iv3.build());
            Unit unit = Unit.INSTANCE;
            builder$iv.put("system", builder$iv2.build());
        }
        if (!list2.isEmpty()) {
            int $i$f$buildJsonArray = 0;
            JsonArrayBuilder builder$iv4 = new JsonArrayBuilder();
            List<ToolSpec> $this$forEachIndexed$iv = list2;
            int i = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String systemText2 = systemText;
                ToolSpec t = (ToolSpec) item$iv;
                int $i$f$buildJsonArray2 = $i$f$buildJsonArray;
                int $i$f$buildJsonArray3 = CollectionsKt.getLastIndex(list2);
                builder$iv4.add(toolJson(t, i == $i$f$buildJsonArray3));
                i = index$iv;
                systemText = systemText2;
                $i$f$buildJsonArray = $i$f$buildJsonArray2;
            }
            Unit unit2 = Unit.INSTANCE;
            builder$iv.put("tools", builder$iv4.build());
        }
        builder$iv.put("messages", buildMessages(list));
        String str = this.thinkingType;
        if (Intrinsics.areEqual(str, UiStates.DISABLED)) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "thinking", new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnthropicModel.request$lambda$20$lambda$17((JsonObjectBuilder) obj);
                }
            });
        } else if (Intrinsics.areEqual(str, "adaptive")) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "thinking", new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnthropicModel.request$lambda$20$lambda$18((JsonObjectBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(builder$iv, "output_config", new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AnthropicModel.request$lambda$20$lambda$19(this.f$0, (JsonObjectBuilder) obj);
                }
            });
        }
        JsonObject payload = builder$iv.build();
        Request.Builder $this$postInference_u24default$iv = ClientHeadersKt.withHeaders(new Request.Builder().url(this.endpoint), this.headers).header("x-api-key", this.apiKey).header("anthropic-version", "2023-06-01");
        InferenceProtocol protocol$iv = InferenceProtocol.Anthropic;
        CoroutineContext context$iv = continuation.getContext();
        if (context$iv.get(TraceCall.INSTANCE) != null || context$iv.get(ModelHttpAttempts.INSTANCE) != null) {
            $this$postInference_u24default$iv.tag(InferenceRequest.class, new InferenceRequest(protocol$iv, payload, protocol$iv.getProvider()));
        }
        return $this$postInference_u24default$iv.post(RequestBody.INSTANCE.create(payload.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence request$lambda$11$lambda$10(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$17(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, UiStates.DISABLED);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$18(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "adaptive");
        JsonElementBuildersKt.put(putJsonObject, "display", "summarized");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$20$lambda$19(AnthropicModel this$0, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "effort", this$0.reasoningEffort);
        return Unit.INSTANCE;
    }

    private final ModelError mapError(int status, String retryAfter, String body) {
        ModelError modelErrorOf = ModelAccessErrors.INSTANCE.of(status, body, this.model);
        if (modelErrorOf == null) {
            if (status == 401 || status == 403) {
                return new ModelError.Auth();
            }
            if (status != 402) {
                boolean z = false;
                if (!StringsKt.contains$default((CharSequence) body, (CharSequence) "credit balance is too low", false, 2, (Object) null)) {
                    if (status == 429) {
                        return new ModelError.RateLimited(HttpSupport.INSTANCE.retryAfterMs(retryAfter));
                    }
                    if (status == 413 || StringsKt.contains$default((CharSequence) body, (CharSequence) "prompt is too long", false, 2, (Object) null) || ModelHttp.INSTANCE.contextTooLong(status, body)) {
                        return new ModelError.ContextTooLong();
                    }
                    if (status == 404) {
                        return new ModelError.ModelNotFound(this.model, ModelAccessErrors.INSTANCE.jsonDetail$core(body));
                    }
                    if (status == 529 || StringsKt.contains$default((CharSequence) body, (CharSequence) "overloaded_error", false, 2, (Object) null)) {
                        return new ModelError.Server(529);
                    }
                    if (500 <= status && status < 600) {
                        z = true;
                    }
                    if (z) {
                        return new ModelError.Server(status);
                    }
                    return new ModelError.BadResponse("HTTP " + status + StringUtils.SPACE + StringsKt.take(body, 200), null, 2, null);
                }
            }
            return new ModelError.QuotaExceeded();
        }
        return modelErrorOf;
    }

    private final JsonObject toolJson(ToolSpec t, boolean last) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, t.getName());
        JsonElementBuildersKt.put(builder$iv, "description", t.getDescription());
        try {
            builder$iv.put("input_schema", this.json.parseToJsonElement(t.getParametersJsonSchema()));
            if (last) {
                builder$iv.put("cache_control", this.ephemeral);
            }
            return builder$iv.build();
        } catch (Exception e) {
            throw new IllegalArgumentException("工具 " + t.getName() + " 的参数 schema 不是合法 JSON", e);
        }
    }

    private final JsonArray buildMessages(List<Message> messages) {
        int iNextIndex;
        AnthropicModel anthropicModel = this;
        List merged = new ArrayList();
        Iterator<Message> it = messages.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Message m = it.next();
            if (m.getRole() != Role.System) {
                String role = m.getRole() == Role.Assistant ? "assistant" : "user";
                List<JsonObject> listAssistantBlocks = Intrinsics.areEqual(role, "assistant") ? anthropicModel.assistantBlocks(m) : anthropicModel.userBlocks(m);
                if (!listAssistantBlocks.isEmpty()) {
                    Pair pair = (Pair) CollectionsKt.lastOrNull(merged);
                    if (Intrinsics.areEqual(pair != null ? (String) pair.getFirst() : null, role)) {
                        CollectionsKt.addAll((Collection) ((Pair) CollectionsKt.last(merged)).getSecond(), listAssistantBlocks);
                    } else {
                        merged.add(TuplesKt.to(role, CollectionsKt.toMutableList((Collection) listAssistantBlocks)));
                    }
                }
            }
        }
        ListIterator iterator$iv = merged.listIterator(merged.size());
        while (true) {
            if (iterator$iv.hasPrevious()) {
                Pair it2 = (Pair) iterator$iv.previous();
                if (Intrinsics.areEqual(it2.getFirst(), "user")) {
                    iNextIndex = iterator$iv.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        int lastUser = iNextIndex;
        int $i$f$buildJsonArray = 0;
        JsonArrayBuilder builder$iv = new JsonArrayBuilder();
        int i = 0;
        List $this$forEachIndexed$iv = merged;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair2 = (Pair) item$iv;
            String role2 = (String) pair2.component1();
            List blocks = (List) pair2.component2();
            List content = index$iv == lastUser ? CollectionsKt.plus((Collection<? extends JsonObject>) CollectionsKt.dropLast(blocks, 1), new JsonObject(MapsKt.plus((Map) CollectionsKt.last(blocks), TuplesKt.to("cache_control", anthropicModel.ephemeral)))) : blocks;
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv2, InterfacesKt.DESCRIBED_ROLE, role2);
            builder$iv2.put("content", new JsonArray(content));
            builder$iv.add(builder$iv2.build());
            anthropicModel = this;
            index$iv = index$iv2;
            merged = merged;
            lastUser = lastUser;
            i = i;
            $i$f$buildJsonArray = $i$f$buildJsonArray;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
        }
        return builder$iv.build();
    }

    private final List<JsonObject> userBlocks(Message m) {
        int $i$f$mapNotNull;
        Iterable $this$mapNotNullTo$iv$iv;
        int $i$f$mapNotNullTo;
        JsonObject jsonObjectBuild;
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
            Part.ToolResult r = (Part.ToolResult) item$iv$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "tool_result");
            JsonElementBuildersKt.put(builder$iv, "tool_use_id", r.getCallId());
            JsonElementBuildersKt.put(builder$iv, "content", r.getContent());
            JsonElementBuildersKt.put(builder$iv, "is_error", Boolean.valueOf(r.isError()));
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
            if (p instanceof Part.Text) {
                JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                $i$f$mapNotNull = $i$f$mapNotNull2;
                JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                JsonElementBuildersKt.put(builder$iv2, "text", ((Part.Text) p).getText());
                jsonObjectBuild = builder$iv2.build();
                $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            } else {
                $i$f$mapNotNull = $i$f$mapNotNull2;
                $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                if ((p instanceof Part.Image) && getCapabilities().getVision()) {
                    JsonObjectBuilder builder$iv3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv3, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, Verifier.IMAGE);
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                    JsonElementBuildersKt.putJsonObject(builder$iv3, "source", new Function1() { // from class: com.mibot.core.model.AnthropicModel$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AnthropicModel.userBlocks$lambda$32$lambda$30$lambda$29(p, (JsonObjectBuilder) obj);
                        }
                    });
                    jsonObjectBuild = builder$iv3.build();
                } else {
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                    if (p instanceof Part.Image) {
                        JsonObjectBuilder builder$iv4 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv4, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                        JsonElementBuildersKt.put(builder$iv4, "text", ResponsesModel.IMAGE_OMITTED);
                        jsonObjectBuild = builder$iv4.build();
                    } else {
                        jsonObjectBuild = null;
                    }
                }
            }
            if (jsonObjectBuild != null) {
                destination$iv$iv3.add(jsonObjectBuild);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
        }
        List rest = (List) destination$iv$iv3;
        return CollectionsKt.plus((Collection) results, (Iterable) rest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userBlocks$lambda$32$lambda$30$lambda$29(Part $p, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "base64");
        JsonElementBuildersKt.put(putJsonObject, "media_type", ((Part.Image) $p).getMime());
        JsonElementBuildersKt.put(putJsonObject, "data", ((Part.Image) $p).getPngBase64());
        return Unit.INSTANCE;
    }

    private final List<JsonObject> assistantBlocks(Message m) {
        int $i$f$mapNotNull;
        JsonObject jsonObject;
        Iterable $this$mapNotNull$iv = m.getParts();
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part p = (Part) element$iv$iv$iv;
            JsonObject jsonObjectBuild = null;
            if (p instanceof Part.Thinking) {
                if (replays((Part.Thinking) p)) {
                    jsonObjectBuild = SignedThinking.INSTANCE.block((Part.Thinking) p, this.endpoint);
                }
                $i$f$mapNotNull = $i$f$mapNotNull2;
            } else {
                $this$mapNotNull$iv = $this$mapNotNull$iv;
                if (!(p instanceof Part.Text)) {
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    if (p instanceof Part.ToolCall) {
                        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, ScriptedToolTurn.STOP_REASON);
                        JsonElementBuildersKt.put(builder$iv, "id", ((Part.ToolCall) p).getId());
                        JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, ((Part.ToolCall) p).getName());
                        try {
                            jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(((Part.ToolCall) p).getArgsJson()));
                        } catch (Exception e) {
                            jsonObject = new JsonObject(MapsKt.emptyMap());
                        }
                        builder$iv.put("input", jsonObject);
                        jsonObjectBuild = builder$iv.build();
                    }
                } else if (((Part.Text) p).getText().length() == 0) {
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                } else {
                    JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    JsonElementBuildersKt.put(builder$iv2, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "text");
                    JsonElementBuildersKt.put(builder$iv2, "text", ((Part.Text) p).getText());
                    jsonObjectBuild = builder$iv2.build();
                }
            }
            if (jsonObjectBuild != null) {
                destination$iv$iv.add(jsonObjectBuild);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull2 = $i$f$mapNotNull;
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0278 A[Catch: Exception -> 0x0297, ModelError -> 0x02af, TryCatch #2 {ModelError -> 0x02af, Exception -> 0x0297, blocks: (B:3:0x0008, B:5:0x001e, B:7:0x0024, B:8:0x0033, B:11:0x003b, B:13:0x0055, B:15:0x005b, B:18:0x0063, B:19:0x006b, B:21:0x0070, B:24:0x0080, B:26:0x0088, B:29:0x008e, B:33:0x0097, B:35:0x00a3, B:38:0x00a9, B:40:0x00af, B:47:0x00c5, B:55:0x00de, B:57:0x00e3, B:59:0x00ff, B:60:0x010b, B:63:0x0118, B:65:0x0120, B:67:0x0126, B:69:0x012c, B:77:0x0140, B:79:0x0154, B:82:0x0166, B:84:0x0172, B:87:0x0178, B:89:0x017e, B:97:0x0194, B:101:0x01b2, B:104:0x01c1, B:106:0x01f6, B:107:0x0201, B:110:0x0229, B:112:0x0237, B:115:0x023d, B:118:0x0245, B:119:0x0249, B:121:0x024d, B:127:0x025f, B:137:0x027a, B:124:0x0256, B:128:0x0262, B:131:0x026b, B:132:0x026e, B:135:0x0275, B:136:0x0278, B:139:0x028d, B:140:0x0296), top: B:150:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0150  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ModelReply parse(String text) throws ModelError {
        JsonArray content;
        StopReason stop;
        String str;
        String it;
        JsonPrimitive jsonPrimitive;
        String it2;
        String it3;
        JsonPrimitive jsonPrimitive2;
        String str2 = "thinking";
        String str3 = "text";
        try {
            JsonObject root = JsonElementKt.getJsonObject(this.json.parseToJsonElement(text));
            JsonElement jsonElement = (JsonElement) root.get((Object) "content");
            if (jsonElement == null || (content = JsonElementKt.getJsonArray(jsonElement)) == null) {
                throw new ModelError.BadResponse("缺少 content", null, 2, null);
            }
            List parts = new ArrayList();
            JsonArray $this$forEach$iv = content;
            for (Object element$iv : $this$forEach$iv) {
                JsonElement el = (JsonElement) element$iv;
                JsonObject b = JsonElementKt.getJsonObject(el);
                JsonElement jsonElement2 = (JsonElement) b.get((Object) ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                String contentOrNull = (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2);
                if (contentOrNull != null) {
                    boolean z = true;
                    switch (contentOrNull.hashCode()) {
                        case -983248288:
                            str = str2;
                            str3 = str3;
                            content = content;
                            $this$forEach$iv = $this$forEach$iv;
                            if (contentOrNull.equals(ScriptedToolTurn.STOP_REASON)) {
                                List list = parts;
                                Object obj = b.get((Object) "id");
                                Intrinsics.checkNotNull(obj);
                                String content2 = JsonElementKt.getJsonPrimitive((JsonElement) obj).getContent();
                                Object obj2 = b.get((Object) HintConstants.AUTOFILL_HINT_NAME);
                                Intrinsics.checkNotNull(obj2);
                                String content3 = JsonElementKt.getJsonPrimitive((JsonElement) obj2).getContent();
                                JsonObject jsonObject = (JsonElement) b.get((Object) "input");
                                if (jsonObject == null) {
                                    jsonObject = new JsonObject(MapsKt.emptyMap());
                                }
                                list.add(new Part.ToolCall(content2, content3, jsonObject.toString(), (String) null, 8, (DefaultConstructorMarker) null));
                            }
                            break;
                        case -882361265:
                            str = str2;
                            content = content;
                            $this$forEach$iv = $this$forEach$iv;
                            if (contentOrNull.equals("redacted_thinking")) {
                                Object obj3 = b.get((Object) "data");
                                JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                if (jsonPrimitive3 != null && (it = JsonElementKt.getContentOrNull(jsonPrimitive3)) != null) {
                                    if (it.length() <= 0) {
                                        z = false;
                                    }
                                    if (!z) {
                                        it = null;
                                    }
                                    if (it != null) {
                                        str3 = str3;
                                        parts.add(new Part.Thinking("", SignedThinking.INSTANCE.redacted(this.endpoint, it)));
                                        break;
                                    }
                                }
                            } else {
                                str3 = str3;
                            }
                            break;
                        case 3556653:
                            str = str2;
                            content = content;
                            $this$forEach$iv = $this$forEach$iv;
                            if (contentOrNull.equals(str3)) {
                                JsonElement jsonElement3 = (JsonElement) b.get((Object) str3);
                                if (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (it2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                                    str3 = str3;
                                } else {
                                    if (it2.length() <= 0) {
                                        z = false;
                                    }
                                    if (!z) {
                                        it2 = null;
                                    }
                                    if (it2 != null) {
                                        parts.add(new Part.Text(it2));
                                        str3 = str3;
                                    } else {
                                        str3 = str3;
                                    }
                                }
                            } else {
                                str3 = str3;
                            }
                            break;
                        case 1224578480:
                            if (contentOrNull.equals(str2)) {
                                Object obj4 = b.get((Object) str2);
                                JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                                String text2 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                                if (text2 == null) {
                                    text2 = "";
                                }
                                Object obj5 = b.get((Object) "signature");
                                str = str2;
                                JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                                if (jsonPrimitive5 == null || (it3 = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null) {
                                    it3 = null;
                                } else if (!(it3.length() > 0)) {
                                    it3 = null;
                                }
                                if (text2.length() <= 0) {
                                    z = false;
                                }
                                if (z || it3 != null) {
                                    List list2 = parts;
                                    String signature = it3 != null ? SignedThinking.INSTANCE.signed(this.endpoint, it3) : null;
                                    list2.add(new Part.Thinking(text2, signature));
                                    str3 = str3;
                                } else {
                                    str3 = str3;
                                    content = content;
                                    $this$forEach$iv = $this$forEach$iv;
                                }
                            } else {
                                str = str2;
                                str3 = str3;
                                content = content;
                                $this$forEach$iv = $this$forEach$iv;
                            }
                            break;
                        default:
                            str = str2;
                            str3 = str3;
                            content = content;
                            $this$forEach$iv = $this$forEach$iv;
                            break;
                    }
                } else {
                    str = str2;
                    str3 = str3;
                    content = content;
                    $this$forEach$iv = $this$forEach$iv;
                }
                str2 = str;
                str3 = str3;
                content = content;
                $this$forEach$iv = $this$forEach$iv;
            }
            Object obj6 = root.get((Object) "stop_reason");
            JsonPrimitive jsonPrimitive6 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
            String contentOrNull2 = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
            if (contentOrNull2 != null) {
                switch (contentOrNull2.hashCode()) {
                    case -983248288:
                        if (contentOrNull2.equals(ScriptedToolTurn.STOP_REASON)) {
                            stop = StopReason.ToolUse;
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 1349567701:
                        if (contentOrNull2.equals("max_tokens")) {
                            stop = StopReason.MaxTokens;
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 1719370590:
                        if (contentOrNull2.equals("stop_sequence")) {
                            stop = StopReason.EndTurn;
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    case 1725563233:
                        if (contentOrNull2.equals("end_turn")) {
                            stop = StopReason.EndTurn;
                        } else {
                            stop = StopReason.Other;
                        }
                        break;
                    default:
                        stop = StopReason.Other;
                        break;
                }
            } else {
                stop = StopReason.Other;
            }
            return new ModelReply(parts, stop, parseUsage((JsonElement) root.get((Object) "usage")));
        } catch (ModelError e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            throw new ModelError.BadResponse(StringsKt.take(message != null ? message : "", 200), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Usage parseUsage(JsonElement el) {
        Integer usage$n;
        JsonObject u = el instanceof JsonObject ? (JsonObject) el : null;
        if (u == null || (usage$n = parseUsage$n(u, "input_tokens")) == null) {
            return null;
        }
        int inT = usage$n.intValue();
        Integer usage$n2 = parseUsage$n(u, "cache_read_input_tokens");
        int cached = usage$n2 != null ? usage$n2.intValue() : 0;
        int i = inT + cached;
        Integer usage$n3 = parseUsage$n(u, "cache_creation_input_tokens");
        int iIntValue = (usage$n3 != null ? usage$n3.intValue() : 0) + i;
        Integer usage$n4 = parseUsage$n(u, "output_tokens");
        return new Usage(iIntValue, usage$n4 != null ? usage$n4.intValue() : 0, cached, 0, 8, null);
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
