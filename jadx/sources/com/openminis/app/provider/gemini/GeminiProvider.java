package com.openminis.app.provider.gemini;

import android.util.Base64;
import android.util.Log;
import com.mibot.cap.web.WebScreen;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMMediaAttachment;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMStreamChunk;
import com.openminis.app.data.model.LLMUsage;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.groups.GroupMessage;
import com.openminis.app.mibot.groups.GroupTurnRunner;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkMonitor;
import com.openminis.app.network.NetworkTagged;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.provider.JsonExtKt;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.LLMProviderKt;
import com.openminis.app.provider.TlsFailure;
import com.openminis.app.provider.UserAgentOverrideKt;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.usage.ProviderUsageParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeminiProvider.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0007\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0001SB#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\\\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001d2\u0006\u0010(\u001a\u00020)H\u0096@¢\u0006\u0002\u0010*Ja\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001d2\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010.J\u001a\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0004H\u0002J&\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00042\u0014\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000109\u0012\u0004\u0012\u00020008H\u0002Ja\u0010:\u001a\b\u0012\u0004\u0012\u00020-0,2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001d2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010.Jk\u0010;\u001a\u0002002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001d2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001d2\b\b\u0002\u0010(\u001a\u00020)2\n\b\u0002\u0010<\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0002\u0010=J\u001e\u0010>\u001a\u0004\u0018\u0001002\u0006\u0010?\u001a\u00020)2\n\b\u0002\u0010@\u001a\u0004\u0018\u000109H\u0002J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u000200H\u0002J\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040D2\u0006\u0010B\u001a\u000200H\u0002J\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u001d2\u0006\u0010B\u001a\u000200H\u0002J*\u0010G\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000200\u0012\u0006\u0012\u0004\u0018\u00010\u00040H0\u001d2\u0006\u0010B\u001a\u000200H\u0002J\u0012\u0010I\u001a\u0004\u0018\u00010\u00042\u0006\u0010B\u001a\u000200H\u0002J\u0012\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010B\u001a\u000200H\u0002J\u0018\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020\u0004H\u0002J\u0010\u0010P\u001a\u00020M2\u0006\u0010Q\u001a\u00020RH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006T"}, d2 = {"Lcom/openminis/app/provider/gemini/GeminiProvider;", "Lcom/openminis/app/provider/LLMProvider;", "Lcom/openminis/app/network/NetworkTagged;", "apiKey", "", "model", "Lcom/openminis/app/data/model/LLMModel;", "basePath", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;)V", "getModel", "()Lcom/openminis/app/data/model/LLMModel;", "setModel", "(Lcom/openminis/app/data/model/LLMModel;)V", "name", "getName", "()Ljava/lang/String;", "baseClient", "Lokhttp3/OkHttpClient;", "netTag", "getNetTag", "setNetTag", "(Ljava/lang/String;)V", "client", "getClient", "()Lokhttp3/OkHttpClient;", "sendMessageClamped", "Lcom/openminis/app/data/model/LLMResponse;", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "systemPrompt", "maxTokens", "", "temperature", "", "imageParts", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamMessageClamped", "Lkotlinx/coroutines/flow/Flow;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lkotlinx/coroutines/flow/Flow;", "inlinePart", "Lorg/json/JSONObject;", "data", "", "declaredMime", "executeWithThinkingRetry", "Lokhttp3/Response;", "method", "bodyFor", "Lkotlin/Function1;", "Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiThinkingFormat;", "rawStreamMessage", "buildRequestBody", "thinkingFormat", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Lcom/openminis/app/provider/thinking/ThinkingRuleResolver$GeminiThinkingFormat;)Lorg/json/JSONObject;", "buildThinkingConfig", "level", "format", "extractText", "json", "extractTextAndThinking", "Lkotlin/Pair;", "extractInlineMedia", "Lcom/openminis/app/data/model/LLMMediaAttachment;", "extractFunctionCalls", "Lkotlin/Triple;", "extractFinishReason", "extractUsage", "Lcom/openminis/app/data/model/LLMUsage;", "mapHttpError", "Lcom/openminis/app/data/model/LLMError;", "statusCode", "body", "mapError", "error", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiProvider implements LLMProvider, NetworkTagged {
    public static final int NARRATED_RESULT_LIMIT = 2000;
    private final String apiKey;
    private final OkHttpClient baseClient;
    private final String basePath;
    private LLMModel model;
    private final String name;
    private String netTag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public GeminiProvider(String apiKey, LLMModel model, String basePath) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        this.apiKey = apiKey;
        this.model = model;
        this.basePath = basePath;
        this.name = "Google";
        this.baseClient = new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.MINUTES).writeTimeout(30L, TimeUnit.SECONDS).connectionPool(NetworkMonitor.Companion.getSharedLLMConnectionPool()).build();
    }

    public /* synthetic */ GeminiProvider(String str, LLMModel lLMModel, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? LLMModel.Companion.getGemini25Flash() : lLMModel, (i & 4) != 0 ? "https://generativelanguage.googleapis.com/v1beta" : str2);
    }

    public static final /* synthetic */ JSONObject access$buildRequestBody(GeminiProvider $this, List messages, String systemPrompt, int maxTokens, Double temperature, List imageParts, List tools, ThinkingLevel thinkingLevel, ThinkingRuleResolver.GeminiThinkingFormat thinkingFormat) {
        return $this.buildRequestBody(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel, thinkingFormat);
    }

    public ThinkingLevel clampThinkingLevel(ThinkingLevel level) {
        return LLMProvider.DefaultImpls.clampThinkingLevel(this, level);
    }

    public boolean echoesReasoningContent(ThinkingLevel thinkingLevel) {
        return LLMProvider.DefaultImpls.echoesReasoningContent(this, thinkingLevel);
    }

    public int effectiveMaxOutputTokens(LLMModel model) {
        return LLMProvider.DefaultImpls.effectiveMaxOutputTokens(this, model);
    }

    public int getDefaultMaxOutputTokens() {
        return LLMProvider.DefaultImpls.getDefaultMaxOutputTokens(this);
    }

    public boolean getStreamTextIsMonolithic() {
        return LLMProvider.DefaultImpls.getStreamTextIsMonolithic(this);
    }

    public Object sendMessage(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation) {
        return LLMProvider.DefaultImpls.sendMessage(this, list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel, continuation);
    }

    public Flow<LLMStreamChunk> streamMessage(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel) {
        return LLMProvider.DefaultImpls.streamMessage(this, list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel);
    }

    public LLMModel getModel() {
        return this.model;
    }

    public void setModel(LLMModel lLMModel) {
        Intrinsics.checkNotNullParameter(lLMModel, "<set-?>");
        this.model = lLMModel;
    }

    public String getName() {
        return this.name;
    }

    public String getNetTag() {
        return this.netTag;
    }

    public void setNetTag(String str) {
        this.netTag = str;
    }

    private final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client(getNetTag(), this.baseClient);
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.gemini.GeminiProvider$sendMessageClamped$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.gemini.GeminiProvider$sendMessageClamped$2", f = "GeminiProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LLMResponse>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ List<LLMMessage> $messages;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ Double $temperature;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ List<AgentToolDefinition> $tools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.$systemPrompt = str;
            this.$maxTokens = i;
            this.$temperature = d;
            this.$imageParts = list2;
            this.$tools = list3;
            this.$thinkingLevel = thinkingLevel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GeminiProvider.this.new AnonymousClass2(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.data.model.LLMError */
        public final Object invokeSuspend(Object obj) throws LLMError {
            String responseBody;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    GeminiProvider geminiProvider = GeminiProvider.this;
                    final GeminiProvider geminiProvider2 = GeminiProvider.this;
                    final List<LLMMessage> list = this.$messages;
                    final String str = this.$systemPrompt;
                    final int i = this.$maxTokens;
                    final Double d = this.$temperature;
                    final List<LLMMessage.ImagePart> list2 = this.$imageParts;
                    final List<AgentToolDefinition> list3 = this.$tools;
                    final ThinkingLevel thinkingLevel = this.$thinkingLevel;
                    Response response = geminiProvider.executeWithThinkingRetry("generateContent", new Function1() { // from class: com.openminis.app.provider.gemini.GeminiProvider$sendMessageClamped$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj2) {
                            return GeminiProvider.access$buildRequestBody(geminiProvider2, list, str, i, d, list2, list3, thinkingLevel, (ThinkingRuleResolver.GeminiThinkingFormat) obj2);
                        }
                    });
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
                        responseBody = "";
                    }
                    if (!response.isSuccessful()) {
                        throw GeminiProvider.this.mapHttpError(response.code(), responseBody);
                    }
                    JSONObject json = new JSONObject(responseBody);
                    String strExtractText = GeminiProvider.this.extractText(json);
                    String finishReason = GeminiProvider.this.extractFinishReason(json);
                    LLMUsage usage = GeminiProvider.this.extractUsage(json);
                    List mediaAttachments = GeminiProvider.this.extractInlineMedia(json);
                    if (finishReason == null) {
                        finishReason = "end_turn";
                    }
                    return new LLMResponse(strExtractText, finishReason, usage, mediaAttachments);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public Object sendMessageClamped(List<LLMMessage> list, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super LLMResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, systemPrompt, maxTokens, temperature, list2, list3, thinkingLevel, null), continuation);
    }

    public Flow<LLMStreamChunk> streamMessageClamped(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        return LLMProviderKt.failOnSilentEmptyCompletion(rawStreamMessage(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel), getName());
    }

    private final JSONObject inlinePart(byte[] data, String declaredMime) throws JSONException {
        ImageBudget.UploadImage upload = ImageBudget.INSTANCE.prepareForUpload(data, declaredMime);
        if (upload == null) {
            JSONObject jSONObjectPut = new JSONObject().put("text", "[Image omitted: its file format could not be converted to one this model accepts]");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject $this$inlinePart_u24lambda_u240 = new JSONObject();
        $this$inlinePart_u24lambda_u240.put("mimeType", upload.getMimeType());
        $this$inlinePart_u24lambda_u240.put("data", upload.base64());
        Unit unit = Unit.INSTANCE;
        JSONObject jSONObjectPut2 = jSONObject.put("inlineData", $this$inlinePart_u24lambda_u240);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.data.model.LLMError */
    public final Response executeWithThinkingRetry(String method, Function1<? super ThinkingRuleResolver.GeminiThinkingFormat, ? extends JSONObject> bodyFor) throws LLMError {
        String sent;
        String errorBody;
        String separator = StringsKt.contains$default(method, '?', false, 2, (Object) null) ? "&" : "?";
        String url = this.basePath + "/models/" + getModel().getId() + ":" + method + separator + "key=" + this.apiKey;
        String instance = getNetTag();
        if (instance == null) {
            instance = this.basePath;
        }
        String modelId = getModel().getId();
        JSONObject first = (JSONObject) bodyFor.invoke(GeminiThinkingRetry.INSTANCE.preferred(instance, modelId));
        Response response = executeWithThinkingRetry$post(this, url, first);
        if (response.code() != 400 || (sent = GeminiThinkingRetry.INSTANCE.thinkingConfigOf(first)) == null) {
            return response;
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (errorBody = responseBodyBody.string()) == null) {
            errorBody = "";
        }
        response.close();
        ThinkingRuleResolver.GeminiThinkingFormat format = GeminiThinkingRetry.INSTANCE.formatFor(errorBody);
        if (format == null) {
            throw mapHttpError(400, errorBody);
        }
        JSONObject second = (JSONObject) bodyFor.invoke(format);
        String resent = GeminiThinkingRetry.INSTANCE.thinkingConfigOf(second);
        if (Intrinsics.areEqual(resent, sent)) {
            throw mapHttpError(400, errorBody);
        }
        AppLogger.INSTANCE.info("Thinking", "[GeminiThinkingRetry] model=" + modelId + " 400 on thinkingConfig " + GeminiThinkingRetry.INSTANCE.describe(sent) + " -> retrying as " + format + " " + GeminiThinkingRetry.INSTANCE.describe(resent));
        Response retried = executeWithThinkingRetry$post(this, url, second);
        if (retried.isSuccessful()) {
            GeminiThinkingRetry.INSTANCE.remember(instance, modelId, format);
        }
        return retried;
    }

    private static final Response executeWithThinkingRetry$post(GeminiProvider this$0, String url, JSONObject body) {
        OkHttpClient client = this$0.getClient();
        Request.Builder builderUrl = new Request.Builder().url(url);
        RequestBody.Companion companion = RequestBody.Companion;
        String string = body.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return client.newCall(UserAgentOverrideKt.applyUserAgentOverride$default(builderUrl.post(companion.create(string, MediaType.Companion.get("application/json"))), (String) null, (String) null, 2, (Object) null).build()).execute();
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.gemini.GeminiProvider$rawStreamMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeminiProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/openminis/app/data/model/LLMStreamChunk;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.gemini.GeminiProvider$rawStreamMessage$1", f = "GeminiProvider.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, WebScreen.KEEP_SNAPSHOTS, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, ReadableCore.MAX_LISTED_NAMES, 6, 6, 6}, l = {199, 206, 209, 216, 220, 224, 231, 239}, m = "invokeSuspend", n = {"$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "text", "started", "$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "started", "$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "fcName", "fcArgs", "fcSig", "toolId", "started", "$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "started", "$this$callbackFlow", "response", "reader", "lastFinishReason", "line", "json", "started", "$this$callbackFlow", "response", "reader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super LLMStreamChunk>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ List<LLMMessage> $messages;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ Double $temperature;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ List<AgentToolDefinition> $tools;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<LLMMessage> list, String str, int i, Double d, List<LLMMessage.ImagePart> list2, List<AgentToolDefinition> list3, ThinkingLevel thinkingLevel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.$systemPrompt = str;
            this.$maxTokens = i;
            this.$temperature = d;
            this.$imageParts = list2;
            this.$tools = list3;
            this.$thinkingLevel = thinkingLevel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = GeminiProvider.this.new AnonymousClass1(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(ProducerScope<? super LLMStreamChunk> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:106:0x031c A[Catch: all -> 0x0473, Exception -> 0x047b, TRY_LEAVE, TryCatch #31 {Exception -> 0x047b, all -> 0x0473, blocks: (B:104:0x0316, B:106:0x031c), top: B:225:0x0316 }] */
        /* JADX WARN: Code duplicated, block: B:113:0x037c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:114:0x037d  */
        /* JADX WARN: Code duplicated, block: B:121:0x03b7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:122:0x03b8  */
        /* JADX WARN: Not initialized variable reg: 13, insn: 0x0094: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:21:0x0092 */
        /* JADX WARN: Not initialized variable reg: 13, insn: 0x009b: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:23:0x0099 */
        /* JADX WARN: Not initialized variable reg: 14, insn: 0x0095: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:21:0x0092 */
        /* JADX WARN: Not initialized variable reg: 14, insn: 0x009c: MOVE (r5 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:23:0x0099 */
        /* JADX WARN: Not initialized variable reg: 15, insn: 0x009d: MOVE (r8 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]) = (r15 I:??[OBJECT, ARRAY] A[D('$this$callbackFlow' kotlinx.coroutines.channels.ProducerScope)]), block:B:23:0x0099 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x0093: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:21:0x0092 */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x009a: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:23:0x0099 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x042b -> B:145:0x0431). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x043a -> B:209:0x0445). Please report as a decompilation issue!!! */
        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
            java.lang.StackOverflowError
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 1386
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.gemini.GeminiProvider.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Flow<LLMStreamChunk> rawStreamMessage(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
        return FlowKt.callbackFlow(new AnonymousClass1(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:122:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0381  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r27v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v51 */
    public final JSONObject buildRequestBody(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel, ThinkingRuleResolver.GeminiThinkingFormat thinkingFormat) throws JSONException, NoWhenBranchMatchedException {
        Set setBuild;
        boolean z;
        int iNextIndex;
        JSONObject jSONObject;
        boolean z2;
        ?? r28;
        List contentParts;
        List list;
        Iterator it;
        ?? r29;
        boolean z3;
        boolean z4;
        JSONObject jSONObject2 = new JSONObject();
        boolean zIsGeminiLevelFamily = ThinkingRuleResolver.INSTANCE.isGeminiLevelFamily(getModel().getId());
        if (zIsGeminiLevelFamily) {
            Set setCreateSetBuilder = SetsKt.createSetBuilder();
            Iterator<LLMMessage> it2 = messages.iterator();
            while (it2.hasNext()) {
                List contentParts2 = it2.next().getContentParts();
                ArrayList arrayList = new ArrayList();
                for (Object obj : contentParts2) {
                    if (obj instanceof AgentContentPart.ToolUse) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = arrayList2;
                    if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                            String thoughtSignature = ((AgentContentPart.ToolUse) it3.next()).getThoughtSignature();
                            if (thoughtSignature == null || thoughtSignature.length() == 0) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            setCreateSetBuilder.add(((AgentContentPart.ToolUse) it4.next()).getId());
                            arrayList2 = arrayList2;
                        }
                    }
                }
            }
            setBuild = SetsKt.build(setCreateSetBuilder);
        } else {
            setBuild = SetsKt.emptySet();
        }
        Set set = setBuild;
        JSONArray jSONArray = new JSONArray();
        ListIterator<LLMMessage> listIterator = messages.listIterator(messages.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (listIterator.previous().getRole() == LLMMessage.Role.USER) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        int i = iNextIndex;
        Iterator it5 = messages.iterator();
        int i2 = 0;
        ?? r5 = jSONArray;
        while (it5.hasNext()) {
            int i3 = i2;
            int i4 = i2 + 1;
            LLMMessage lLMMessage = (LLMMessage) it5.next();
            String str = lLMMessage.getRole() == LLMMessage.Role.USER ? GroupMessage.ROLE_USER : "model";
            ?? jSONObject3 = new JSONObject();
            jSONObject3.put("role", str);
            ?? jSONArray2 = new JSONArray();
            String str2 = " ";
            if (lLMMessage.getContentParts().isEmpty()) {
                jSONObject = jSONObject2;
                z2 = zIsGeminiLevelFamily;
                r28 = r5;
                if (i3 == i && !imageParts.isEmpty()) {
                    for (LLMMessage.ImagePart imagePart : imageParts) {
                        jSONArray2.put(inlinePart(imagePart.getData(), imagePart.getMimeType()));
                    }
                }
                String content = lLMMessage.getContent();
                if (!(content.length() == 0)) {
                    str2 = content;
                }
                jSONArray2.put(new JSONObject().put("text", str2));
            } else {
                if (lLMMessage.getRole() == LLMMessage.Role.USER) {
                    List contentParts3 = lLMMessage.getContentParts();
                    if ((contentParts3 instanceof Collection) && contentParts3.isEmpty()) {
                        z4 = false;
                    } else {
                        Iterator it6 = contentParts3.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                z4 = false;
                                break;
                            }
                            List list2 = contentParts3;
                            if (((AgentContentPart) it6.next()) instanceof AgentContentPart.ToolResult) {
                                z4 = true;
                                break;
                            }
                            contentParts3 = list2;
                        }
                    }
                    if (z4) {
                        List contentParts4 = lLMMessage.getContentParts();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : contentParts4) {
                            List list3 = contentParts4;
                            String str3 = str;
                            if (((AgentContentPart) obj2) instanceof AgentContentPart.ToolResult) {
                                arrayList4.add(obj2);
                            }
                            contentParts4 = list3;
                            str = str3;
                        }
                        ArrayList arrayList5 = arrayList4;
                        List contentParts5 = lLMMessage.getContentParts();
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj3 : contentParts5) {
                            List list4 = contentParts5;
                            JSONObject jSONObject4 = jSONObject2;
                            if (!(((AgentContentPart) obj3) instanceof AgentContentPart.ToolResult)) {
                                arrayList6.add(obj3);
                            }
                            contentParts5 = list4;
                            jSONObject2 = jSONObject4;
                        }
                        jSONObject = jSONObject2;
                        contentParts = CollectionsKt.plus(arrayList5, arrayList6);
                    } else {
                        jSONObject = jSONObject2;
                        contentParts = lLMMessage.getContentParts();
                    }
                } else {
                    jSONObject = jSONObject2;
                    contentParts = lLMMessage.getContentParts();
                }
                Iterator it7 = contentParts.iterator();
                ?? r6 = r5;
                while (it7.hasNext()) {
                    AgentContentPart.Text text = (AgentContentPart) it7.next();
                    if (text instanceof AgentContentPart.Text) {
                        if (text.getText().length() > 0) {
                            jSONArray2.put(new JSONObject().put("text", text.getText()));
                        }
                        Unit unit = Unit.INSTANCE;
                        list = contentParts;
                        it = it7;
                        zIsGeminiLevelFamily = zIsGeminiLevelFamily;
                        r29 = r6;
                    } else if (!(text instanceof AgentContentPart.ToolUse)) {
                        list = contentParts;
                        it = it7;
                        zIsGeminiLevelFamily = zIsGeminiLevelFamily;
                        r29 = r6;
                        if (text instanceof AgentContentPart.ToolResult) {
                            if (set.contains(((AgentContentPart.ToolResult) text).getId())) {
                                jSONArray2.put(new JSONObject().put("text", INSTANCE.narratedToolResult$app_githubDebug(((AgentContentPart.ToolResult) text).getContent(), ((AgentContentPart.ToolResult) text).isError())));
                                byte[] imageData = ((AgentContentPart.ToolResult) text).getImageData();
                                if (imageData != null) {
                                    if (!(imageData.length == 0)) {
                                        jSONArray2.put(inlinePart(imageData, ((AgentContentPart.ToolResult) text).getImageMimeType()));
                                    }
                                }
                            } else {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("name", ((AgentContentPart.ToolResult) text).getName());
                                JSONObject jSONObject6 = new JSONObject();
                                String content2 = ((AgentContentPart.ToolResult) text).getContent();
                                if (content2.length() == 0) {
                                    content2 = " ";
                                }
                                jSONObject6.put("result", content2);
                                if (((AgentContentPart.ToolResult) text).isError()) {
                                    z3 = true;
                                    jSONObject6.put("error", true);
                                } else {
                                    z3 = true;
                                }
                                jSONObject5.put("response", jSONObject6);
                                jSONArray2.put(new JSONObject().put("functionResponse", jSONObject5));
                                byte[] imageData2 = ((AgentContentPart.ToolResult) text).getImageData();
                                if (imageData2 != null) {
                                    if (!(imageData2.length == 0 ? z3 : false)) {
                                        jSONArray2.put(inlinePart(imageData2, ((AgentContentPart.ToolResult) text).getImageMimeType()));
                                    }
                                }
                            }
                            Unit unit2 = Unit.INSTANCE;
                        } else {
                            if (!(text instanceof AgentContentPart.ImageData)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            jSONArray2.put(inlinePart(((AgentContentPart.ImageData) text).getData(), ((AgentContentPart.ImageData) text).getMimeType()));
                        }
                    } else if (set.contains(((AgentContentPart.ToolUse) text).getId())) {
                        list = contentParts;
                        it = it7;
                        jSONArray2.put(new JSONObject().put("text", INSTANCE.narratedToolCall$app_githubDebug(((AgentContentPart.ToolUse) text).getName(), ((AgentContentPart.ToolUse) text).getInput())));
                        zIsGeminiLevelFamily = zIsGeminiLevelFamily;
                        r29 = r6;
                    } else {
                        list = contentParts;
                        it = it7;
                        JSONObject jSONObject7 = new JSONObject();
                        if (zIsGeminiLevelFamily) {
                            String thoughtSignature2 = ((AgentContentPart.ToolUse) text).getThoughtSignature();
                            if (!(thoughtSignature2 == null || thoughtSignature2.length() == 0)) {
                                jSONObject7.put("thoughtSignature", ((AgentContentPart.ToolUse) text).getThoughtSignature());
                            }
                        }
                        JSONObject jSONObject8 = new JSONObject();
                        r29 = r6;
                        jSONObject8.put("name", ((AgentContentPart.ToolUse) text).getName());
                        jSONObject8.put("args", ((AgentContentPart.ToolUse) text).getInput());
                        Unit unit3 = Unit.INSTANCE;
                        jSONObject7.put("functionCall", jSONObject8);
                        jSONArray2.put(jSONObject7);
                    }
                    contentParts = list;
                    it7 = it;
                    zIsGeminiLevelFamily = zIsGeminiLevelFamily;
                    r6 = r29;
                }
                z2 = zIsGeminiLevelFamily;
                r28 = r6;
            }
            if (jSONArray2.length() == 0) {
                jSONArray2.put(new JSONObject().put("text", "(empty)"));
            }
            jSONObject3.put("parts", jSONArray2);
            ?? r1 = r28;
            r1.put(jSONObject3);
            r5 = r1;
            it5 = it5;
            i2 = i4;
            zIsGeminiLevelFamily = z2;
            jSONObject2 = jSONObject;
        }
        ?? r27 = jSONObject2;
        r27.put("contents", r5);
        List outputModalities = getModel().getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        boolean zContains = outputModalities.contains("audio");
        if (systemPrompt != null && !zContains) {
            r27.put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", systemPrompt))));
        }
        if (!tools.isEmpty()) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator<AgentToolDefinition> it8 = tools.iterator();
            while (it8.hasNext()) {
                jSONArray3.put(it8.next().toGeminiJson());
            }
            r27.put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", jSONArray3)));
            r27.put("toolConfig", new JSONObject().put("functionCallingConfig", new JSONObject().put("mode", "AUTO")));
        }
        JSONObject jSONObject9 = new JSONObject();
        jSONObject9.put("maxOutputTokens", maxTokens);
        if (temperature != null) {
            jSONObject9.put("temperature", temperature.doubleValue());
        }
        JSONObject jSONObjectBuildThinkingConfig = buildThinkingConfig(thinkingLevel, thinkingFormat);
        if (jSONObjectBuildThinkingConfig != null) {
            jSONObject9.put("thinkingConfig", jSONObjectBuildThinkingConfig);
        }
        List outputModalities2 = getModel().getOutputModalities();
        if (outputModalities2 == null) {
            outputModalities2 = CollectionsKt.emptyList();
        }
        if (outputModalities2.contains("audio")) {
            jSONObject9.put("responseModalities", new JSONArray().put("AUDIO"));
        } else if (outputModalities2.contains("image")) {
            jSONObject9.put("responseModalities", new JSONArray().put("TEXT").put("IMAGE"));
        }
        r27.put("generationConfig", jSONObject9);
        return r27;
    }

    static /* synthetic */ JSONObject buildThinkingConfig$default(GeminiProvider geminiProvider, ThinkingLevel thinkingLevel, ThinkingRuleResolver.GeminiThinkingFormat geminiThinkingFormat, int i, Object obj) {
        if ((i & 2) != 0) {
            geminiThinkingFormat = null;
        }
        return geminiProvider.buildThinkingConfig(thinkingLevel, geminiThinkingFormat);
    }

    private final JSONObject buildThinkingConfig(ThinkingLevel level, ThinkingRuleResolver.GeminiThinkingFormat format) {
        String strJoinToString$default;
        Iterator<String> itKeys;
        Sequence sequenceAsSequence;
        Sequence sequenceSorted;
        JSONObject cfg = ThinkingRuleResolver.INSTANCE.geminiThinkingConfig(getModel().getId(), level, format);
        AppLogger appLogger = AppLogger.INSTANCE;
        String id = getModel().getId();
        String strName = level.name();
        if (cfg == null || (itKeys = cfg.keys()) == null || (sequenceAsSequence = SequencesKt.asSequence(itKeys)) == null || (sequenceSorted = SequencesKt.sorted(sequenceAsSequence)) == null || (strJoinToString$default = SequencesKt.joinToString$default(sequenceSorted, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
            strJoinToString$default = "";
        }
        appLogger.info("Thinking", "[resolve] provider=gemini model=" + id + " level=" + strName + " keys=[" + strJoinToString$default + "]");
        return cfg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractText(JSONObject json) {
        return (String) extractTextAndThinking(json).getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> extractTextAndThinking(JSONObject json) throws JSONException {
        JSONObject first;
        JSONObject content;
        JSONArray parts;
        JSONArray candidates = json.optJSONArray("candidates");
        if (candidates != null && (first = candidates.optJSONObject(0)) != null && (content = first.optJSONObject("content")) != null && (parts = content.optJSONArray("parts")) != null) {
            StringBuilder textBuilder = new StringBuilder();
            StringBuilder thinkingBuilder = new StringBuilder();
            int length = parts.length();
            for (int i = 0; i < length; i++) {
                JSONObject part = parts.getJSONObject(i);
                Intrinsics.checkNotNull(part);
                String text = JsonExtKt.safeOptString(part, "text", "");
                if (!(text.length() == 0)) {
                    if (part.optBoolean("thought", false)) {
                        thinkingBuilder.append(text);
                    } else {
                        textBuilder.append(text);
                    }
                }
            }
            String string = textBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return TuplesKt.to(string, thinkingBuilder.toString());
        }
        return TuplesKt.to("", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final List<LLMMediaAttachment> extractInlineMedia(JSONObject json) {
        JSONObject content;
        JSONArray parts;
        JSONObject inline;
        LLMMediaAttachment.MediaType type;
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("candidates");
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        JSONArray candidates = jSONArrayOptJSONArray;
        ?? r4 = 0;
        JSONObject first = candidates.optJSONObject(0);
        if (first != null && (content = first.optJSONObject("content")) != null && (parts = content.optJSONArray("parts")) != null) {
            List out = new ArrayList();
            int length = parts.length();
            int i = 0;
            while (i < length) {
                JSONObject part = parts.optJSONObject(i);
                if (part != null && (inline = part.optJSONObject("inlineData")) != null) {
                    String mime = JsonExtKt.safeOptString(inline, "mimeType", "");
                    String b64 = JsonExtKt.safeOptString(inline, "data", "");
                    if ((mime.length() == 0 ? 1 : r4) == 0) {
                        if ((b64.length() != 0 ? r4 : 1) == 0) {
                            try {
                                byte[] bytes = Base64.decode(b64, (int) r4);
                                if (StringsKt.startsWith$default(mime, "image/", (boolean) r4, 2, (Object) null)) {
                                    type = LLMMediaAttachment.MediaType.IMAGE;
                                } else if (StringsKt.startsWith$default(mime, "audio/", (boolean) r4, 2, (Object) null)) {
                                    type = LLMMediaAttachment.MediaType.AUDIO;
                                } else {
                                    type = StringsKt.startsWith$default(mime, "video/", (boolean) r4, 2, (Object) null) ? LLMMediaAttachment.MediaType.VIDEO : LLMMediaAttachment.MediaType.IMAGE;
                                }
                                Log.d("ModelUseImage", "gemini inlineData received: mime=" + mime + " bytes=" + bytes.length);
                                Intrinsics.checkNotNull(bytes);
                                out.add(new LLMMediaAttachment(type, mime, bytes));
                            } catch (Throwable e) {
                                Log.d("ModelUseImage", "gemini inlineData base64 decode failed: " + e.getMessage());
                            }
                        }
                    }
                }
                i++;
                candidates = candidates;
                r4 = 0;
            }
            return out;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Triple<String, JSONObject, String>> extractFunctionCalls(JSONObject json) throws JSONException {
        JSONObject first;
        JSONObject content;
        JSONArray parts;
        JSONArray candidates = json.optJSONArray("candidates");
        if (candidates != null && (first = candidates.optJSONObject(0)) != null && (content = first.optJSONObject("content")) != null && (parts = content.optJSONArray("parts")) != null) {
            List calls = new ArrayList();
            int length = parts.length();
            for (int i = 0; i < length; i++) {
                JSONObject part = parts.getJSONObject(i);
                JSONObject fc = part.optJSONObject("functionCall");
                if (fc != null) {
                    String name = JsonExtKt.safeOptString(fc, "name", "");
                    JSONObject args = fc.optJSONObject("args");
                    if (args == null) {
                        args = new JSONObject();
                    }
                    Intrinsics.checkNotNull(part);
                    String strSafeOptString = JsonExtKt.safeOptString(part, "thoughtSignature", "");
                    if (strSafeOptString.length() == 0) {
                        strSafeOptString = null;
                    }
                    String sig = strSafeOptString;
                    if (name.length() > 0) {
                        calls.add(new Triple(name, args, sig));
                    }
                }
            }
            return calls;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractFinishReason(JSONObject json) {
        JSONArray candidates = json.optJSONArray("candidates");
        if (candidates == null) {
            return null;
        }
        JSONObject first = candidates.optJSONObject(0);
        if (first == null) {
            return null;
        }
        String strSafeOptString = JsonExtKt.safeOptString(first, "finishReason", "");
        if (strSafeOptString.length() == 0) {
            return null;
        }
        String reason = strSafeOptString;
        if (Intrinsics.areEqual(reason, "STOP")) {
            return "end_turn";
        }
        if (Intrinsics.areEqual(reason, "MAX_TOKENS")) {
            return "max_tokens";
        }
        String lowerCase = reason.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMUsage extractUsage(JSONObject json) {
        JSONObject usage = json.optJSONObject("usageMetadata");
        if (usage == null) {
            return null;
        }
        return INSTANCE.parseUsageMetadata(usage);
    }

    /* JADX INFO: compiled from: GeminiProvider.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u0017\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/provider/gemini/GeminiProvider$Companion;", "", "<init>", "()V", "NARRATED_RESULT_LIMIT", "", "narratedToolCall", "", "name", "input", "Lorg/json/JSONObject;", "narratedToolCall$app_githubDebug", "narratedToolResult", "content", "isError", "", "narratedToolResult$app_githubDebug", "canonicalJson", "value", "canonicalJson$app_githubDebug", "parseUsageMetadata", "Lcom/openminis/app/data/model/LLMUsage;", "usage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String narratedToolCall$app_githubDebug(String name, JSONObject input) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(input, "input");
            return "Earlier in this conversation, the " + name + " tool was run with arguments " + canonicalJson$app_githubDebug(input) + ".";
        }

        public static /* synthetic */ String narratedToolResult$app_githubDebug$default(Companion companion, String str, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.narratedToolResult$app_githubDebug(str, z);
        }

        public final String narratedToolResult$app_githubDebug(String content, boolean isError) {
            Intrinsics.checkNotNullParameter(content, "content");
            String lead = isError ? "It failed" : "It returned";
            if (content.length() == 0) {
                return isError ? "It failed with no output." : "It returned no output.";
            }
            if (content.length() <= 2000) {
                return lead + ":\n" + content;
            }
            return lead + " (showing the first 2000 of " + content.length() + " characters):\n" + StringsKt.take(content, GeminiProvider.NARRATED_RESULT_LIMIT);
        }

        public final String canonicalJson$app_githubDebug(final Object value) {
            Object obj;
            if (value instanceof JSONObject) {
                Iterator<String> itKeys = ((JSONObject) value).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                return SequencesKt.joinToString$default(SequencesKt.sorted(SequencesKt.asSequence(itKeys)), ",", "{", "}", 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.gemini.GeminiProvider$Companion$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return GeminiProvider.Companion.canonicalJson$lambda$0(value, (String) obj2);
                    }
                }, 24, (Object) null);
            }
            if (value instanceof JSONArray) {
                return CollectionsKt.joinToString$default(RangesKt.until(0, ((JSONArray) value).length()), ",", "[", "]", 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.provider.gemini.GeminiProvider$Companion$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj2) {
                        return GeminiProvider.Companion.canonicalJson$lambda$1(value, ((Integer) obj2).intValue());
                    }
                }, 24, (Object) null);
            }
            if (value == null || Intrinsics.areEqual(value, JSONObject.NULL)) {
                return "null";
            }
            if (!(value instanceof String)) {
                if (value instanceof Number) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Companion companion2 = this;
                        obj = Result.constructor-impl(JSONObject.numberToString((Number) value));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    return (String) (Result.isFailure-impl(obj) ? "null" : obj);
                }
                if (value instanceof Boolean) {
                    return String.valueOf(((Boolean) value).booleanValue());
                }
                String strQuote = JSONObject.quote(value.toString());
                Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
                return strQuote;
            }
            String strQuote2 = JSONObject.quote((String) value);
            Intrinsics.checkNotNullExpressionValue(strQuote2, "quote(...)");
            return strQuote2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence canonicalJson$lambda$0(Object $value, String k) {
            return JSONObject.quote(k) + ":" + GeminiProvider.INSTANCE.canonicalJson$app_githubDebug(((JSONObject) $value).opt(k));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence canonicalJson$lambda$1(Object $value, int it) {
            return GeminiProvider.INSTANCE.canonicalJson$app_githubDebug(((JSONArray) $value).opt(it));
        }

        public final LLMUsage parseUsageMetadata(JSONObject usage) {
            Intrinsics.checkNotNullParameter(usage, "usage");
            return ProviderUsageParser.INSTANCE.gemini(usage).toLLMUsage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMError mapHttpError(int statusCode, String body) {
        switch (statusCode) {
            case 401:
            case 403:
                return new LLMError.InvalidApiKey((String) null, 1, (DefaultConstructorMarker) null);
            case 402:
            default:
                if (statusCode == 429) {
                    return new LLMError.RateLimited();
                }
                String message = "Gemini API error " + statusCode + ": " + StringsKt.take(body, GroupTurnRunner.SYSTEM_OVERHEAD);
                Set transientCodes = SetsKt.setOf(new Integer[]{500, 502, 503, 504, 529});
                return transientCodes.contains(Integer.valueOf(statusCode)) ? new LLMError.TransientError(message, Integer.valueOf(statusCode)) : new LLMError.ProviderError(message, Integer.valueOf(statusCode));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMError mapError(Throwable error) {
        if (error instanceof LLMError) {
            return (LLMError) error;
        }
        LLMError it = TlsFailure.INSTANCE.toLLMError(error, this.basePath);
        if (it != null) {
            return it;
        }
        return error instanceof IOException ? new LLMError.NetworkError(error) : new LLMError.Unknown(error);
    }
}
