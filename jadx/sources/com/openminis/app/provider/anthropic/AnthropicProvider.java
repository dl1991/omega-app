package com.openminis.app.provider.anthropic;

import android.util.Log;
import com.omegabot.ui.OLayer;
import com.openminis.app.auth.ClaudeOAuthManager;
import com.openminis.app.data.model.AgentContentPart;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentTypesKt;
import com.openminis.app.data.model.LLMError;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.LLMStreamChunk;
import com.openminis.app.data.model.LLMUsage;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.model.WireToolIdMap;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.network.NetworkMonitor;
import com.openminis.app.network.NetworkTagged;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.provider.JsonExtKt;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.LLMProviderKt;
import com.openminis.app.provider.MinisUserAgent;
import com.openminis.app.provider.TlsFailure;
import com.openminis.app.provider.UserAgentOverrideKt;
import com.openminis.app.provider.thinking.ThinkingRuleResolver;
import com.openminis.app.quota.QuotaObservationSink;
import com.openminis.app.usage.ProviderUsageParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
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

/* JADX INFO: compiled from: AnthropicProvider.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0002fgB9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010!\u001a\u00020\"H\u0002J\\\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\b\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u00102\u001a\u00020\u001a2\b\u00103\u001a\u0004\u0018\u0001042\f\u00105\u001a\b\u0012\u0004\u0012\u0002060/2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080/2\u0006\u00109\u001a\u00020:H\u0096@¢\u0006\u0002\u0010;Ja\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\b\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u00102\u001a\u00020\u001a2\b\u00103\u001a\u0004\u0018\u0001042\f\u00105\u001a\b\u0012\u0004\u0012\u0002060/2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080/2\u0006\u00109\u001a\u00020:H\u0016¢\u0006\u0002\u0010?Ja\u0010@\u001a\b\u0012\u0004\u0012\u00020>0=2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\b\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u00102\u001a\u00020\u001a2\b\u00103\u001a\u0004\u0018\u0001042\f\u00105\u001a\b\u0012\u0004\u0012\u0002060/2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080/2\u0006\u00109\u001a\u00020:H\u0002¢\u0006\u0002\u0010?J\u0019\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\bDJg\u0010E\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\b\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u00102\u001a\u00020\u001a2\u0006\u0010F\u001a\u00020\t2\b\u00103\u001a\u0004\u0018\u0001042\f\u00105\u001a\b\u0012\u0004\u0012\u0002060/2\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002080/2\b\b\u0002\u00109\u001a\u00020:H\u0002¢\u0006\u0002\u0010GJ\u001c\u0010H\u001a\b\u0012\u0004\u0012\u0002000/2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0002J\u0010\u0010I\u001a\u00020\t2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010J\u001a\u00020\tH\u0002J$\u0010K\u001a\u00020B2\f\u0010L\u001a\b\u0012\u0004\u0012\u0002000/2\f\u00105\u001a\b\u0012\u0004\u0012\u0002060/H\u0002J\u001a\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010Q\u001a\u00020B2\u0006\u0010.\u001a\u00020BH\u0002J\u001e\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\"2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\"0VH\u0002J\u0010\u0010W\u001a\u00020S2\u0006\u0010.\u001a\u00020BH\u0002J\u0018\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\"H\u0002J\u0010\u0010\\\u001a\u00020-2\u0006\u0010]\u001a\u00020\"H\u0002J\u0010\u0010^\u001a\u00020_2\u0006\u0010]\u001a\u00020\"H\u0002J\u0018\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u001a2\u0006\u0010[\u001a\u00020\u0004H\u0002J\u0010\u0010c\u001a\u00020a2\u0006\u0010d\u001a\u00020eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R\u000e\u0010#\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010&\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0018R\u0014\u0010)\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006h"}, d2 = {"Lcom/openminis/app/provider/anthropic/AnthropicProvider;", "Lcom/openminis/app/provider/LLMProvider;", "Lcom/openminis/app/network/NetworkTagged;", "apiKey", "", "model", "Lcom/openminis/app/data/model/LLMModel;", "basePath", "isOAuth", "", "customUserAgent", "<init>", "(Ljava/lang/String;Lcom/openminis/app/data/model/LLMModel;Ljava/lang/String;ZLjava/lang/String;)V", "getModel", "()Lcom/openminis/app/data/model/LLMModel;", "setModel", "(Lcom/openminis/app/data/model/LLMModel;)V", "()Z", "name", "getName", "()Ljava/lang/String;", "quotaInstanceId", "getQuotaInstanceId", "setQuotaInstanceId", "(Ljava/lang/String;)V", "defaultMaxOutputTokens", "", "getDefaultMaxOutputTokens", "()I", "enhancedCache", "getEnhancedCache", "setEnhancedCache", "(Z)V", "ephemeralCacheControl", "Lorg/json/JSONObject;", "isCustomEndpoint", "baseClient", "Lokhttp3/OkHttpClient;", "netTag", "getNetTag", "setNetTag", "client", "getClient", "()Lokhttp3/OkHttpClient;", "sendMessageClamped", "Lcom/openminis/app/data/model/LLMResponse;", "messages", "", "Lcom/openminis/app/data/model/LLMMessage;", "systemPrompt", "maxTokens", "temperature", "", "imageParts", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "tools", "Lcom/openminis/app/data/model/AgentToolDefinition;", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamMessageClamped", "Lkotlinx/coroutines/flow/Flow;", "Lcom/openminis/app/data/model/LLMStreamChunk;", "(Ljava/util/List;Ljava/lang/String;ILjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lkotlinx/coroutines/flow/Flow;", "rawStreamMessage", "resolveSystemPrompt", "Lorg/json/JSONArray;", "userPrompt", "resolveSystemPrompt$app_githubDebug", "buildRequestBody", "stream", "(Ljava/util/List;Ljava/lang/String;IZLjava/lang/Double;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/data/model/ThinkingLevel;)Lorg/json/JSONObject;", "stripOrphanToolResults", "echoesReasoningContent", "shouldEchoInterleavedThinking", "buildMessages", "rawMessages", "imageBlock", "data", "", "declaredMime", "mergeConsecutiveSameRole", "collectContentBlocks", "", "msg", "out", "", "injectMessageCacheControl", "buildRequest", "Lokhttp3/Request;", "bodyStr", "body", "parseResponse", "json", "parseUsage", "Lcom/openminis/app/data/model/LLMUsage;", "mapHttpError", "Lcom/openminis/app/data/model/LLMError;", "statusCode", "mapError", "error", "", "OffThinking", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnthropicProvider implements LLMProvider, NetworkTagged {
    private final String apiKey;
    private final OkHttpClient baseClient;
    private final String basePath;
    private final String customUserAgent;
    private boolean enhancedCache;
    private final boolean isCustomEndpoint;
    private final boolean isOAuth;
    private LLMModel model;
    private final String name;
    private String netTag;
    private String quotaInstanceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AnthropicProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OffThinking.values().length];
            try {
                iArr[OffThinking.OMIT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffThinking.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffThinking.BETWEEN_TOOLS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OffThinking.LOW_EFFORT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LLMMessage.Role.values().length];
            try {
                iArr2[LLMMessage.Role.ASSISTANT.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[LLMMessage.Role.USER.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public AnthropicProvider(String apiKey, LLMModel model, String basePath, boolean isOAuth, String customUserAgent) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(basePath, "basePath");
        this.apiKey = apiKey;
        this.model = model;
        this.basePath = basePath;
        this.isOAuth = isOAuth;
        this.customUserAgent = customUserAgent;
        this.name = "Anthropic";
        this.isCustomEndpoint = !Intrinsics.areEqual(this.basePath, "https://api.anthropic.com");
        this.baseClient = new OkHttpClient.Builder().connectTimeout(30L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.MINUTES).writeTimeout(30L, TimeUnit.SECONDS).connectionPool(NetworkMonitor.Companion.getSharedLLMConnectionPool()).build();
    }

    public /* synthetic */ AnthropicProvider(String str, LLMModel lLMModel, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? LLMModel.Companion.getClaudeHaiku45() : lLMModel, (i & 4) != 0 ? "https://api.anthropic.com" : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str3);
    }

    public ThinkingLevel clampThinkingLevel(ThinkingLevel level) {
        return LLMProvider.DefaultImpls.clampThinkingLevel(this, level);
    }

    public int effectiveMaxOutputTokens(LLMModel model) {
        return LLMProvider.DefaultImpls.effectiveMaxOutputTokens(this, model);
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

    /* JADX INFO: renamed from: isOAuth, reason: from getter */
    public final boolean getIsOAuth() {
        return this.isOAuth;
    }

    public String getName() {
        return this.name;
    }

    public final String getQuotaInstanceId() {
        return this.quotaInstanceId;
    }

    public final void setQuotaInstanceId(String str) {
        this.quotaInstanceId = str;
    }

    public int getDefaultMaxOutputTokens() {
        return 64000;
    }

    public final boolean getEnhancedCache() {
        return this.enhancedCache;
    }

    public final void setEnhancedCache(boolean z) {
        this.enhancedCache = z;
    }

    private final JSONObject ephemeralCacheControl() throws JSONException {
        JSONObject $this$ephemeralCacheControl_u24lambda_u240 = new JSONObject().put("type", "ephemeral");
        if (this.enhancedCache) {
            $this$ephemeralCacheControl_u24lambda_u240.put("ttl", "1h");
        }
        Intrinsics.checkNotNullExpressionValue($this$ephemeralCacheControl_u24lambda_u240, "apply(...)");
        return $this$ephemeralCacheControl_u24lambda_u240;
    }

    public String getNetTag() {
        return this.netTag;
    }

    public void setNetTag(String str) {
        this.netTag = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client(getNetTag(), this.baseClient);
    }

    /* JADX INFO: renamed from: com.openminis.app.provider.anthropic.AnthropicProvider$sendMessageClamped$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/model/LLMResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.anthropic.AnthropicProvider$sendMessageClamped$2", f = "AnthropicProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
            return AnthropicProvider.this.new AnonymousClass2(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LLMResponse> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.data.model.LLMError */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws JSONException, LLMError, NoWhenBranchMatchedException {
            String responseBody;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    JSONObject body = AnthropicProvider.this.buildRequestBody(this.$messages, this.$systemPrompt, this.$maxTokens, false, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel);
                    AnthropicProvider anthropicProvider = AnthropicProvider.this;
                    String string = body.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Request request = anthropicProvider.buildRequest(string, body);
                    Response response = AnthropicProvider.this.getClient().newCall(request).execute();
                    if (AnthropicProvider.this.getIsOAuth()) {
                        QuotaObservationSink.INSTANCE.recordAnthropicResponse(AnthropicProvider.this.getQuotaInstanceId(), response.headers());
                    }
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null || (responseBody = responseBodyBody.string()) == null) {
                        responseBody = "";
                    }
                    if (!response.isSuccessful()) {
                        throw AnthropicProvider.this.mapHttpError(response.code(), responseBody);
                    }
                    JSONObject json = new JSONObject(responseBody);
                    return AnthropicProvider.this.parseResponse(json);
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

    /* JADX INFO: renamed from: com.openminis.app.provider.anthropic.AnthropicProvider$rawStreamMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnthropicProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/openminis/app/data/model/LLMStreamChunk;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.provider.anthropic.AnthropicProvider$rawStreamMessage$1", f = "AnthropicProvider.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, OLayer.INNER, OLayer.INNER, OLayer.INNER, OLayer.INNER, OLayer.INNER, OLayer.INNER, OLayer.INNER, OLayer.ACCENT, OLayer.ACCENT, OLayer.ACCENT, OLayer.ACCENT, OLayer.ACCENT, OLayer.ACCENT, OLayer.ACCENT, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS, MikovaDisplayManager.MAX_SCREENS}, l = {243, 245, 255, 263, 267, 277, 290, 298, 305, 354}, m = "invokeSuspend", n = {"$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "event", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "toolInputBuffer", "line", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line", "event", "$this$callbackFlow", "response", "reader", "currentToolId", "currentToolName", "toolInputBuffer", "line"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super LLMStreamChunk>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<LLMMessage.ImagePart> $imageParts;
        final /* synthetic */ int $maxTokens;
        final /* synthetic */ List<LLMMessage> $messages;
        final /* synthetic */ String $systemPrompt;
        final /* synthetic */ Double $temperature;
        final /* synthetic */ ThinkingLevel $thinkingLevel;
        final /* synthetic */ List<AgentToolDefinition> $tools;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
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
            Continuation<Unit> anonymousClass1 = AnthropicProvider.this.new AnonymousClass1(this.$messages, this.$systemPrompt, this.$maxTokens, this.$temperature, this.$imageParts, this.$tools, this.$thinkingLevel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(ProducerScope<? super LLMStreamChunk> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:263:0x0a67 A[Catch: all -> 0x082b, Exception -> 0x0831, TRY_LEAVE, TryCatch #6 {all -> 0x082b, blocks: (B:79:0x047d, B:81:0x048d, B:84:0x04a2, B:86:0x04b1, B:88:0x04c0, B:89:0x04c5, B:92:0x04cb, B:94:0x04e6, B:98:0x0507, B:101:0x0515, B:103:0x051d, B:105:0x0523, B:107:0x052b, B:113:0x05a0, B:117:0x05b8, B:120:0x05cc, B:121:0x05d6, B:123:0x05e1, B:126:0x05f9, B:132:0x0610, B:134:0x061c, B:136:0x064b, B:142:0x06a4, B:145:0x06b2, B:150:0x06c7, B:156:0x0706, B:159:0x0720, B:164:0x0735, B:171:0x077c, B:176:0x07a0, B:180:0x07b4, B:183:0x0819, B:179:0x07ad, B:189:0x0844, B:192:0x0865, B:194:0x086b, B:201:0x087e, B:204:0x088c, B:208:0x08c3, B:225:0x0949, B:228:0x098f, B:211:0x08cc, B:214:0x08d5, B:215:0x08de, B:217:0x08e6, B:218:0x090f, B:221:0x0918, B:222:0x093f, B:226:0x096b, B:203:0x0886, B:229:0x0990, B:232:0x09b0, B:258:0x0a56, B:261:0x0a61, B:263:0x0a67), top: B:350:0x047d }] */
        /* JADX WARN: Code duplicated, block: B:265:0x0a8e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:266:0x0a8f  */
        /* JADX WARN: Code duplicated, block: B:274:0x0abc  */
        /* JADX WARN: Code duplicated, block: B:278:0x0ac7 A[Catch: all -> 0x0b6d, Exception -> 0x0b74, TryCatch #19 {Exception -> 0x0b74, all -> 0x0b6d, blocks: (B:276:0x0ac1, B:278:0x0ac7, B:280:0x0acf, B:286:0x0ade, B:288:0x0ae2, B:291:0x0aec, B:295:0x0af9, B:297:0x0b01, B:303:0x0b12, B:306:0x0b18, B:308:0x0b22, B:314:0x0b31, B:317:0x0b37), top: B:362:0x0ac1 }] */
        /* JADX WARN: Code duplicated, block: B:287:0x0ae1  */
        /* JADX WARN: Code duplicated, block: B:290:0x0aea A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:292:0x0af3  */
        /* JADX WARN: Code duplicated, block: B:295:0x0af9 A[Catch: all -> 0x0b6d, Exception -> 0x0b74, TryCatch #19 {Exception -> 0x0b74, all -> 0x0b6d, blocks: (B:276:0x0ac1, B:278:0x0ac7, B:280:0x0acf, B:286:0x0ade, B:288:0x0ae2, B:291:0x0aec, B:295:0x0af9, B:297:0x0b01, B:303:0x0b12, B:306:0x0b18, B:308:0x0b22, B:314:0x0b31, B:317:0x0b37), top: B:362:0x0ac1 }] */
        /* JADX WARN: Code duplicated, block: B:304:0x0b15  */
        /* JADX WARN: Code duplicated, block: B:306:0x0b18 A[Catch: all -> 0x0b6d, Exception -> 0x0b74, TryCatch #19 {Exception -> 0x0b74, all -> 0x0b6d, blocks: (B:276:0x0ac1, B:278:0x0ac7, B:280:0x0acf, B:286:0x0ade, B:288:0x0ae2, B:291:0x0aec, B:295:0x0af9, B:297:0x0b01, B:303:0x0b12, B:306:0x0b18, B:308:0x0b22, B:314:0x0b31, B:317:0x0b37), top: B:362:0x0ac1 }] */
        /* JADX WARN: Code duplicated, block: B:308:0x0b22 A[Catch: all -> 0x0b6d, Exception -> 0x0b74, TryCatch #19 {Exception -> 0x0b74, all -> 0x0b6d, blocks: (B:276:0x0ac1, B:278:0x0ac7, B:280:0x0acf, B:286:0x0ade, B:288:0x0ae2, B:291:0x0aec, B:295:0x0af9, B:297:0x0b01, B:303:0x0b12, B:306:0x0b18, B:308:0x0b22, B:314:0x0b31, B:317:0x0b37), top: B:362:0x0ac1 }] */
        /* JADX WARN: Code duplicated, block: B:310:0x0b2a  */
        /* JADX WARN: Code duplicated, block: B:311:0x0b2c  */
        /* JADX WARN: Code duplicated, block: B:313:0x0b2f  */
        /* JADX WARN: Code duplicated, block: B:319:0x0b5a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:320:0x0b5b  */
        /* JADX WARN: Code duplicated, block: B:354:0x04c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:377:0x0a61 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:381:0x0bb3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:386:0x0493 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:393:0x0a47 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x048d A[Catch: all -> 0x082b, Exception -> 0x0831, TryCatch #6 {all -> 0x082b, blocks: (B:79:0x047d, B:81:0x048d, B:84:0x04a2, B:86:0x04b1, B:88:0x04c0, B:89:0x04c5, B:92:0x04cb, B:94:0x04e6, B:98:0x0507, B:101:0x0515, B:103:0x051d, B:105:0x0523, B:107:0x052b, B:113:0x05a0, B:117:0x05b8, B:120:0x05cc, B:121:0x05d6, B:123:0x05e1, B:126:0x05f9, B:132:0x0610, B:134:0x061c, B:136:0x064b, B:142:0x06a4, B:145:0x06b2, B:150:0x06c7, B:156:0x0706, B:159:0x0720, B:164:0x0735, B:171:0x077c, B:176:0x07a0, B:180:0x07b4, B:183:0x0819, B:179:0x07ad, B:189:0x0844, B:192:0x0865, B:194:0x086b, B:201:0x087e, B:204:0x088c, B:208:0x08c3, B:225:0x0949, B:228:0x098f, B:211:0x08cc, B:214:0x08d5, B:215:0x08de, B:217:0x08e6, B:218:0x090f, B:221:0x0918, B:222:0x093f, B:226:0x096b, B:203:0x0886, B:229:0x0990, B:232:0x09b0, B:258:0x0a56, B:261:0x0a61, B:263:0x0a67), top: B:350:0x047d }] */
        /* JADX WARN: Code duplicated, block: B:84:0x04a2 A[Catch: all -> 0x082b, Exception -> 0x0831, TryCatch #6 {all -> 0x082b, blocks: (B:79:0x047d, B:81:0x048d, B:84:0x04a2, B:86:0x04b1, B:88:0x04c0, B:89:0x04c5, B:92:0x04cb, B:94:0x04e6, B:98:0x0507, B:101:0x0515, B:103:0x051d, B:105:0x0523, B:107:0x052b, B:113:0x05a0, B:117:0x05b8, B:120:0x05cc, B:121:0x05d6, B:123:0x05e1, B:126:0x05f9, B:132:0x0610, B:134:0x061c, B:136:0x064b, B:142:0x06a4, B:145:0x06b2, B:150:0x06c7, B:156:0x0706, B:159:0x0720, B:164:0x0735, B:171:0x077c, B:176:0x07a0, B:180:0x07b4, B:183:0x0819, B:179:0x07ad, B:189:0x0844, B:192:0x0865, B:194:0x086b, B:201:0x087e, B:204:0x088c, B:208:0x08c3, B:225:0x0949, B:228:0x098f, B:211:0x08cc, B:214:0x08d5, B:215:0x08de, B:217:0x08e6, B:218:0x090f, B:221:0x0918, B:222:0x093f, B:226:0x096b, B:203:0x0886, B:229:0x0990, B:232:0x09b0, B:258:0x0a56, B:261:0x0a61, B:263:0x0a67), top: B:350:0x047d }] */
        /* JADX WARN: Code duplicated, block: B:86:0x04b1 A[Catch: all -> 0x082b, Exception -> 0x0831, TRY_LEAVE, TryCatch #6 {all -> 0x082b, blocks: (B:79:0x047d, B:81:0x048d, B:84:0x04a2, B:86:0x04b1, B:88:0x04c0, B:89:0x04c5, B:92:0x04cb, B:94:0x04e6, B:98:0x0507, B:101:0x0515, B:103:0x051d, B:105:0x0523, B:107:0x052b, B:113:0x05a0, B:117:0x05b8, B:120:0x05cc, B:121:0x05d6, B:123:0x05e1, B:126:0x05f9, B:132:0x0610, B:134:0x061c, B:136:0x064b, B:142:0x06a4, B:145:0x06b2, B:150:0x06c7, B:156:0x0706, B:159:0x0720, B:164:0x0735, B:171:0x077c, B:176:0x07a0, B:180:0x07b4, B:183:0x0819, B:179:0x07ad, B:189:0x0844, B:192:0x0865, B:194:0x086b, B:201:0x087e, B:204:0x088c, B:208:0x08c3, B:225:0x0949, B:228:0x098f, B:211:0x08cc, B:214:0x08d5, B:215:0x08de, B:217:0x08e6, B:218:0x090f, B:221:0x0918, B:222:0x093f, B:226:0x096b, B:203:0x0886, B:229:0x0990, B:232:0x09b0, B:258:0x0a56, B:261:0x0a61, B:263:0x0a67), top: B:350:0x047d }] */
        /* JADX WARN: Code duplicated, block: B:92:0x04cb A[Catch: all -> 0x082b, Exception -> 0x0831, TRY_ENTER, TryCatch #6 {all -> 0x082b, blocks: (B:79:0x047d, B:81:0x048d, B:84:0x04a2, B:86:0x04b1, B:88:0x04c0, B:89:0x04c5, B:92:0x04cb, B:94:0x04e6, B:98:0x0507, B:101:0x0515, B:103:0x051d, B:105:0x0523, B:107:0x052b, B:113:0x05a0, B:117:0x05b8, B:120:0x05cc, B:121:0x05d6, B:123:0x05e1, B:126:0x05f9, B:132:0x0610, B:134:0x061c, B:136:0x064b, B:142:0x06a4, B:145:0x06b2, B:150:0x06c7, B:156:0x0706, B:159:0x0720, B:164:0x0735, B:171:0x077c, B:176:0x07a0, B:180:0x07b4, B:183:0x0819, B:179:0x07ad, B:189:0x0844, B:192:0x0865, B:194:0x086b, B:201:0x087e, B:204:0x088c, B:208:0x08c3, B:225:0x0949, B:228:0x098f, B:211:0x08cc, B:214:0x08d5, B:215:0x08de, B:217:0x08e6, B:218:0x090f, B:221:0x0918, B:222:0x093f, B:226:0x096b, B:203:0x0886, B:229:0x0990, B:232:0x09b0, B:258:0x0a56, B:261:0x0a61, B:263:0x0a67), top: B:350:0x047d }] */
        /* JADX WARN: Code duplicated, block: B:93:0x04e4  */
        /* JADX WARN: Failed to apply debug info
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 31921. Try increasing type updates limit count.
        	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:61)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:298)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 18, insn: 0x022e: MOVE (r9 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:39:0x022d */
        /* JADX WARN: Not initialized variable reg: 18, insn: 0x02dc: MOVE (r9 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:49:0x02db */
        /* JADX WARN: Not initialized variable reg: 19, insn: 0x0226: MOVE (r5 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:37:0x0225 */
        /* JADX WARN: Not initialized variable reg: 19, insn: 0x0230: MOVE (r2 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:39:0x022d */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x0228: MOVE (r11 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:37:0x0225 */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x0232: MOVE (r11 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:39:0x022d */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x02d4: MOVE (r5 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:47:0x02d3 */
        /* JADX WARN: Not initialized variable reg: 20, insn: 0x02de: MOVE (r2 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY] A[D('reader' java.io.BufferedReader)]), block:B:49:0x02db */
        /* JADX WARN: Not initialized variable reg: 21, insn: 0x02d6: MOVE (r11 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:47:0x02d3 */
        /* JADX WARN: Not initialized variable reg: 21, insn: 0x02e0: MOVE (r11 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY] A[D('response' okhttp3.Response)]), block:B:49:0x02db */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r6v1, names: [$result], types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v137 */
        /* JADX WARN: Type inference failed for: r6v138 */
        /* JADX WARN: Type inference failed for: r6v139 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v140 */
        /* JADX WARN: Type inference failed for: r6v141 */
        /* JADX WARN: Type inference failed for: r6v142 */
        /* JADX WARN: Type inference failed for: r6v143 */
        /* JADX WARN: Type inference failed for: r6v35 */
        /* JADX WARN: Type inference failed for: r6v58 */
        /* JADX WARN: Type inference failed for: r7v0, names: [$this$callbackFlow], types: [kotlinx.coroutines.channels.ProducerScope] */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v51 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:320:0x0b5b -> B:321:0x0b5f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
            java.lang.StackOverflowError
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r49) {
            /*
                Method dump skipped, instruction units count: 3192
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.provider.anthropic.AnthropicProvider.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Flow<LLMStreamChunk> rawStreamMessage(List<LLMMessage> messages, String systemPrompt, int maxTokens, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) {
        return FlowKt.callbackFlow(new AnonymousClass1(messages, systemPrompt, maxTokens, temperature, imageParts, tools, thinkingLevel, null));
    }

    public final JSONArray resolveSystemPrompt$app_githubDebug(String userPrompt) throws JSONException {
        String tail;
        String claudeCodePrefix = ClaudeOAuthManager.Companion.getANTHROPIC_OAUTH_IDENTIFIER_PROMPT();
        boolean z = true;
        if (this.isOAuth) {
            if (userPrompt == null) {
                tail = "";
            } else if (StringsKt.startsWith$default(userPrompt, claudeCodePrefix, false, 2, (Object) null)) {
                tail = StringsKt.trimStart(StringsKt.removePrefix(userPrompt, claudeCodePrefix), new char[]{'\n'});
            } else {
                tail = userPrompt;
            }
            JSONArray arr = new JSONArray();
            JSONObject $this$resolveSystemPrompt_u24lambda_u241 = new JSONObject();
            $this$resolveSystemPrompt_u24lambda_u241.put("type", "text");
            $this$resolveSystemPrompt_u24lambda_u241.put("text", claudeCodePrefix);
            arr.put($this$resolveSystemPrompt_u24lambda_u241);
            if (tail.length() > 0) {
                JSONObject $this$resolveSystemPrompt_u24lambda_u242 = new JSONObject();
                $this$resolveSystemPrompt_u24lambda_u242.put("type", "text");
                $this$resolveSystemPrompt_u24lambda_u242.put("text", tail);
                $this$resolveSystemPrompt_u24lambda_u242.put("cache_control", ephemeralCacheControl());
                arr.put($this$resolveSystemPrompt_u24lambda_u242);
            }
            return arr;
        }
        String str = userPrompt;
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject $this$resolveSystemPrompt_u24lambda_u243 = new JSONObject();
        $this$resolveSystemPrompt_u24lambda_u243.put("type", "text");
        $this$resolveSystemPrompt_u24lambda_u243.put("text", userPrompt);
        $this$resolveSystemPrompt_u24lambda_u243.put("cache_control", ephemeralCacheControl());
        return jSONArray.put($this$resolveSystemPrompt_u24lambda_u243);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ JSONObject buildRequestBody$default(AnthropicProvider anthropicProvider, List list, String str, int i, boolean z, Double d, List list2, List list3, ThinkingLevel thinkingLevel, int i2, Object obj) {
        List listEmptyList;
        ThinkingLevel thinkingLevel2;
        if ((i2 & 64) == 0) {
            listEmptyList = list3;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i2 & 128) == 0) {
            thinkingLevel2 = thinkingLevel;
        } else {
            thinkingLevel2 = ThinkingLevel.OFF;
        }
        return anthropicProvider.buildRequestBody(list, str, i, z, d, list2, listEmptyList, thinkingLevel2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject buildRequestBody(List<LLMMessage> messages, String systemPrompt, int maxTokens, boolean stream, Double temperature, List<LLMMessage.ImagePart> imageParts, List<AgentToolDefinition> tools, ThinkingLevel thinkingLevel) throws JSONException, NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("model", getModel().getId());
        jSONObject.put("max_tokens", maxTokens);
        jSONObject.put("stream", stream);
        if (temperature != null && !thinkingLevel.isEnabled() && !INSTANCE.modelRejectsTemperature(getModel().getId())) {
            jSONObject.put("temperature", temperature.doubleValue());
        }
        Map thinkShape = ThinkingRuleResolver.INSTANCE.anthropicThinkingShape(getModel().getId(), getModel().getSupportsReasoning(), thinkingLevel, maxTokens);
        AppLogger.INSTANCE.info("Thinking", "[resolve] provider=anthropic model=" + getModel().getId() + " level=" + thinkingLevel.name() + " shape=[" + CollectionsKt.joinToString$default(CollectionsKt.sorted(thinkShape.keySet()), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "]" + (thinkingLevel.isEnabled() ? "" : " off=" + INSTANCE.offThinking(getModel().getId()).name()));
        if (thinkingLevel.isEnabled()) {
            if (INSTANCE.modelUsesAdaptiveThinking(getModel().getId())) {
                JSONObject $this$buildRequestBody_u24lambda_u244 = new JSONObject();
                $this$buildRequestBody_u24lambda_u244.put("type", "adaptive");
                $this$buildRequestBody_u24lambda_u244.put("display", "summarized");
                Unit unit = Unit.INSTANCE;
                jSONObject.put("thinking", $this$buildRequestBody_u24lambda_u244);
                JSONObject $this$buildRequestBody_u24lambda_u245 = new JSONObject();
                $this$buildRequestBody_u24lambda_u245.put("effort", INSTANCE.thinkingEffort(thinkingLevel));
                Unit unit2 = Unit.INSTANCE;
                jSONObject.put("output_config", $this$buildRequestBody_u24lambda_u245);
            } else {
                int budgetTokens = INSTANCE.thinkingBudget(maxTokens, thinkingLevel);
                if (budgetTokens > 0) {
                    JSONObject $this$buildRequestBody_u24lambda_u246 = new JSONObject();
                    $this$buildRequestBody_u24lambda_u246.put("type", "enabled");
                    $this$buildRequestBody_u24lambda_u246.put("budget_tokens", budgetTokens);
                    Unit unit3 = Unit.INSTANCE;
                    jSONObject.put("thinking", $this$buildRequestBody_u24lambda_u246);
                    if (!INSTANCE.modelRejectsTemperature(getModel().getId())) {
                        jSONObject.put("temperature", 1);
                    }
                }
                Unit unit4 = Unit.INSTANCE;
            }
        } else {
            switch (WhenMappings.$EnumSwitchMapping$0[INSTANCE.offThinking(getModel().getId()).ordinal()]) {
                case 1:
                    Unit unit5 = Unit.INSTANCE;
                    break;
                case 2:
                    jSONObject.put("thinking", new JSONObject().put("type", "disabled"));
                    break;
                case 3:
                    jSONObject.put("thinking", new JSONObject().put("type", "between_tools"));
                    break;
                case OLayer.INNER /* 4 */:
                    JSONObject $this$buildRequestBody_u24lambda_u247 = new JSONObject();
                    $this$buildRequestBody_u24lambda_u247.put("type", "adaptive");
                    $this$buildRequestBody_u24lambda_u247.put("display", "summarized");
                    Unit unit6 = Unit.INSTANCE;
                    jSONObject.put("thinking", $this$buildRequestBody_u24lambda_u247);
                    jSONObject.put("output_config", new JSONObject().put("effort", "low"));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        JSONArray systemArray = resolveSystemPrompt$app_githubDebug(systemPrompt);
        if (systemArray != null) {
            jSONObject.put("system", systemArray);
        }
        if (!tools.isEmpty()) {
            JSONArray toolsArray = new JSONArray();
            int i = 0;
            for (AgentToolDefinition tool : tools) {
                int i2 = i;
                i++;
                JSONObject toolJson = tool.toAnthropicJson();
                toolJson.put("eager_input_streaming", true);
                if (i2 == CollectionsKt.getLastIndex(tools)) {
                    toolJson.put("cache_control", ephemeralCacheControl());
                }
                toolsArray.put(toolJson);
            }
            jSONObject.put("tools", toolsArray);
            jSONObject.put("tool_choice", new JSONObject().put("type", "auto"));
        }
        JSONArray rawMessages = buildMessages(messages, imageParts);
        JSONArray merged = mergeConsecutiveSameRole(rawMessages);
        injectMessageCacheControl(merged);
        jSONObject.put("messages", merged);
        return jSONObject;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:49:0x0187  */
    private final List<LLMMessage> stripOrphanToolResults(List<LLMMessage> messages) throws NoWhenBranchMatchedException {
        boolean z;
        boolean zContains;
        Set setEmptySet = SetsKt.emptySet();
        ArrayList result = new ArrayList(messages.size());
        int i = 0;
        for (LLMMessage msg : messages) {
            int i2 = i;
            i++;
            switch (WhenMappings.$EnumSwitchMapping$1[msg.getRole().ordinal()]) {
                case 1:
                    Iterable $this$filterIsInstance$iv = msg.getContentParts();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterIsInstance$iv) {
                        if (element$iv$iv instanceof AgentContentPart.ToolUse) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        AgentContentPart.ToolUse it = (AgentContentPart.ToolUse) item$iv$iv;
                        destination$iv$iv2.add(it.getId());
                    }
                    setEmptySet = CollectionsKt.toSet((List) destination$iv$iv2);
                    result.add(msg);
                    break;
                case 2:
                    List original = msg.getContentParts();
                    if (original.isEmpty()) {
                        result.add(msg);
                    } else {
                        List $this$filter$iv = original;
                        Collection destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv) {
                            AgentContentPart.ToolResult toolResult = (AgentContentPart) element$iv$iv2;
                            if (toolResult instanceof AgentContentPart.ToolResult) {
                                zContains = setEmptySet.contains(toolResult.getId());
                            } else {
                                zContains = true;
                            }
                            if (zContains) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        List kept = (List) destination$iv$iv3;
                        if (kept.size() != original.size()) {
                            int dropped = original.size() - kept.size();
                            Log.i("AnthropicProvider", "Stripped " + dropped + " orphan tool_result block(s) from outbound payload (idx=" + i2 + ")");
                            result.add(LLMMessage.copy$default(msg, (LLMMessage.Role) null, (String) null, (List) null, (List) null, kept, (String) null, (String) null, 111, (Object) null));
                        } else {
                            result.add(msg);
                        }
                    }
                    setEmptySet = SetsKt.emptySet();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        ArrayList $this$filter$iv2 = result;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv2) {
            LLMMessage m = (LLMMessage) element$iv$iv3;
            if (!m.getContentParts().isEmpty()) {
                z = true;
            } else if (m.getContent().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        return (List) destination$iv$iv4;
    }

    public boolean echoesReasoningContent(ThinkingLevel thinkingLevel) {
        Intrinsics.checkNotNullParameter(thinkingLevel, "thinkingLevel");
        return shouldEchoInterleavedThinking();
    }

    private final boolean shouldEchoInterleavedThinking() {
        boolean modelMayReason = !Intrinsics.areEqual(getModel().getSupportsReasoning(), false);
        boolean modelRequiresInterleave = getModel().getInterleavedReasoningField() != null;
        return modelMayReason && modelRequiresInterleave && this.isCustomEndpoint;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:71:0x025c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x025e  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v15, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    private final JSONArray buildMessages(List<LLMMessage> rawMessages, List<LLMMessage.ImagePart> imageParts) throws JSONException, NoWhenBranchMatchedException {
        WireToolIdMap wireToolIdMap;
        ?? r20;
        Iterator it;
        int i;
        List<LLMMessage> list;
        boolean z;
        int iNextIndex;
        Iterator it2;
        ?? r21;
        List<LLMMessage> listStripOrphanToolResults = stripOrphanToolResults(rawMessages);
        boolean zShouldEchoInterleavedThinking = shouldEchoInterleavedThinking();
        int i2 = 1;
        WireToolIdMap wireToolIdMap2 = new WireToolIdMap((Function1) null, 1, (DefaultConstructorMarker) null);
        JSONArray jSONArray = new JSONArray();
        Iterator it3 = listStripOrphanToolResults.iterator();
        int i3 = 0;
        ?? r4 = jSONArray;
        while (it3.hasNext()) {
            int i4 = i3;
            int i5 = i3 + i2;
            LLMMessage lLMMessage = (LLMMessage) it3.next();
            ?? jSONObject = new JSONObject();
            jSONObject.put("role", lLMMessage.getRole().getValue());
            if (lLMMessage.getContentParts().isEmpty()) {
                wireToolIdMap = wireToolIdMap2;
                r20 = r4;
                it = it3;
                i = i5;
                if (lLMMessage.getRole() == LLMMessage.Role.USER) {
                    List<LLMMessage> list2 = listStripOrphanToolResults;
                    ListIterator<LLMMessage> listIterator = list2.listIterator(list2.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            list = listStripOrphanToolResults;
                            iNextIndex = -1;
                            break;
                        }
                        list = listStripOrphanToolResults;
                        if (listIterator.previous().getRole() == LLMMessage.Role.USER) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                        listStripOrphanToolResults = list;
                    }
                    z = i4 == iNextIndex;
                    if (!z && !imageParts.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        for (LLMMessage.ImagePart imagePart : imageParts) {
                            jSONArray2.put(imageBlock(imagePart.getData(), imagePart.getMimeType()));
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", "text");
                        jSONObject2.put("text", lLMMessage.getContent());
                        jSONArray2.put(jSONObject2);
                        jSONObject.put("content", jSONArray2);
                    } else if (zShouldEchoInterleavedThinking || lLMMessage.getRole() != LLMMessage.Role.ASSISTANT) {
                        jSONObject.put("content", lLMMessage.getContent());
                    } else {
                        JSONArray jSONArray3 = new JSONArray();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("type", "thinking");
                        String reasoningContent = lLMMessage.getReasoningContent();
                        jSONObject3.put("thinking", reasoningContent != null ? reasoningContent : "");
                        jSONArray3.put(jSONObject3);
                        if (lLMMessage.getContent().length() > 0) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("type", "text");
                            jSONObject4.put("text", lLMMessage.getContent());
                            jSONArray3.put(jSONObject4);
                        }
                        jSONObject.put("content", jSONArray3);
                    }
                } else {
                    list = listStripOrphanToolResults;
                }
                if (!z) {
                    if (zShouldEchoInterleavedThinking) {
                        jSONObject.put("content", lLMMessage.getContent());
                    } else {
                        jSONObject.put("content", lLMMessage.getContent());
                    }
                } else if (zShouldEchoInterleavedThinking) {
                    jSONObject.put("content", lLMMessage.getContent());
                } else {
                    jSONObject.put("content", lLMMessage.getContent());
                }
            } else {
                ?? jSONArray4 = new JSONArray();
                if (zShouldEchoInterleavedThinking) {
                    it = it3;
                    i = i5;
                    if (lLMMessage.getRole() == LLMMessage.Role.ASSISTANT) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("type", "thinking");
                        String reasoningContent2 = lLMMessage.getReasoningContent();
                        jSONObject5.put("thinking", reasoningContent2 != null ? reasoningContent2 : "");
                        jSONArray4.put(jSONObject5);
                    }
                } else {
                    it = it3;
                    i = i5;
                }
                Iterator it4 = lLMMessage.getContentParts().iterator();
                ?? r5 = r4;
                while (it4.hasNext()) {
                    AgentContentPart.Text text = (AgentContentPart) it4.next();
                    if (text instanceof AgentContentPart.Text) {
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("type", "text");
                        it2 = it4;
                        jSONObject6.put("text", text.getText());
                        jSONArray4.put(jSONObject6);
                        r21 = r5;
                    } else {
                        it2 = it4;
                        if (text instanceof AgentContentPart.ToolUse) {
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("type", "tool_use");
                            r21 = r5;
                            jSONObject7.put("id", wireToolIdMap2.idFor(((AgentContentPart.ToolUse) text).getId()));
                            jSONObject7.put("name", ((AgentContentPart.ToolUse) text).getName());
                            jSONObject7.put("input", ((AgentContentPart.ToolUse) text).getInput());
                            jSONArray4.put(jSONObject7);
                        } else {
                            r21 = r5;
                            if (text instanceof AgentContentPart.ToolResult) {
                                JSONArray jSONArray5 = new JSONArray();
                                JSONObject jSONObject8 = new JSONObject();
                                jSONObject8.put("type", "text");
                                jSONObject8.put("text", ((AgentContentPart.ToolResult) text).getContent());
                                jSONArray5.put(jSONObject8);
                                if (((AgentContentPart.ToolResult) text).getImageData() != null && ((AgentContentPart.ToolResult) text).getImageMimeType() != null) {
                                    jSONArray5.put(imageBlock(((AgentContentPart.ToolResult) text).getImageData(), ((AgentContentPart.ToolResult) text).getImageMimeType()));
                                }
                                JSONObject jSONObject9 = new JSONObject();
                                jSONObject9.put("type", "tool_result");
                                jSONObject9.put("tool_use_id", wireToolIdMap2.idFor(((AgentContentPart.ToolResult) text).getId()));
                                jSONObject9.put("content", jSONArray5);
                                if (((AgentContentPart.ToolResult) text).isError()) {
                                    jSONObject9.put("is_error", true);
                                }
                                jSONArray4.put(jSONObject9);
                            } else {
                                if (!(text instanceof AgentContentPart.ImageData)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                jSONArray4.put(imageBlock(((AgentContentPart.ImageData) text).getData(), ((AgentContentPart.ImageData) text).getMimeType()));
                            }
                        }
                    }
                    r5 = r21;
                    it4 = it2;
                    wireToolIdMap2 = wireToolIdMap2;
                }
                wireToolIdMap = wireToolIdMap2;
                r20 = r5;
                jSONObject.put("content", jSONArray4);
                list = listStripOrphanToolResults;
            }
            ?? r1 = r20;
            r1.put(jSONObject);
            r4 = r1;
            it3 = it;
            i3 = i;
            listStripOrphanToolResults = list;
            wireToolIdMap2 = wireToolIdMap;
            i2 = 1;
        }
        ?? r2 = r4;
        AgentTypesKt.logWireToolIds("anthropic", wireToolIdMap2);
        return r2;
    }

    private final JSONObject imageBlock(byte[] data, String declaredMime) throws JSONException {
        ImageBudget.UploadImage upload = ImageBudget.INSTANCE.prepareForUpload(data, declaredMime);
        if (upload == null) {
            JSONObject $this$imageBlock_u24lambda_u2420 = new JSONObject();
            $this$imageBlock_u24lambda_u2420.put("type", "text");
            $this$imageBlock_u24lambda_u2420.put("text", "[Image omitted: its file format could not be converted to one this model accepts]");
            return $this$imageBlock_u24lambda_u2420;
        }
        JSONObject $this$imageBlock_u24lambda_u2422 = new JSONObject();
        $this$imageBlock_u24lambda_u2422.put("type", "image");
        JSONObject $this$imageBlock_u24lambda_u2422_u24lambda_u2421 = new JSONObject();
        $this$imageBlock_u24lambda_u2422_u24lambda_u2421.put("type", "base64");
        $this$imageBlock_u24lambda_u2422_u24lambda_u2421.put("media_type", upload.getMimeType());
        $this$imageBlock_u24lambda_u2422_u24lambda_u2421.put("data", upload.base64());
        Unit unit = Unit.INSTANCE;
        $this$imageBlock_u24lambda_u2422.put("source", $this$imageBlock_u24lambda_u2422_u24lambda_u2421);
        return $this$imageBlock_u24lambda_u2422;
    }

    private final JSONArray mergeConsecutiveSameRole(JSONArray messages) throws JSONException {
        boolean z;
        JSONArray jSONArray = messages;
        if (messages.length() <= 1) {
            return jSONArray;
        }
        JSONArray result = new JSONArray();
        int i = 0;
        while (i < messages.length()) {
            JSONObject current = jSONArray.getJSONObject(i);
            String role = current.getString("role");
            List contentBlocks = new ArrayList();
            Intrinsics.checkNotNull(current);
            collectContentBlocks(current, contentBlocks);
            int j = i + 1;
            while (j < messages.length() && Intrinsics.areEqual(jSONArray.getJSONObject(j).getString("role"), role)) {
                JSONObject jSONObject = jSONArray.getJSONObject(j);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                collectContentBlocks(jSONObject, contentBlocks);
                j++;
            }
            if (j > i + 1 || !contentBlocks.isEmpty()) {
                if (Intrinsics.areEqual(role, "assistant")) {
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : contentBlocks) {
                        JSONObject it = (JSONObject) element$iv$iv;
                        if (Intrinsics.areEqual(it.optString("type"), "thinking")) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    List thinking = (List) destination$iv$iv;
                    List $this$filter$iv = contentBlocks;
                    int $i$f$filter = 0;
                    Collection destination$iv$iv2 = new ArrayList();
                    Iterator it2 = $this$filter$iv.iterator();
                    while (true) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        if (!it2.hasNext()) {
                            break;
                        }
                        int i2 = i;
                        Object element$iv$iv2 = it2.next();
                        JSONObject current2 = current;
                        JSONObject it3 = (JSONObject) element$iv$iv2;
                        int $i$f$filter2 = $i$f$filter;
                        String t = it3.optString("type");
                        if ((Intrinsics.areEqual(t, "thinking") || Intrinsics.areEqual(t, "tool_use")) ? false : true) {
                            destination$iv$iv2.add(element$iv$iv2);
                        }
                        i = i2;
                        $this$filter$iv = $this$filter$iv2;
                        current = current2;
                        $i$f$filter = $i$f$filter2;
                    }
                    List other = (List) destination$iv$iv2;
                    List $this$filter$iv3 = contentBlocks;
                    int $i$f$filter3 = 0;
                    Collection destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv3 : $this$filter$iv3) {
                        Iterable $this$filter$iv4 = $this$filter$iv3;
                        JSONObject it4 = (JSONObject) element$iv$iv3;
                        int $i$f$filter4 = $i$f$filter3;
                        if (Intrinsics.areEqual(it4.optString("type"), "tool_use")) {
                            destination$iv$iv3.add(element$iv$iv3);
                        }
                        $this$filter$iv3 = $this$filter$iv4;
                        $i$f$filter3 = $i$f$filter4;
                    }
                    List toolUse = (List) destination$iv$iv3;
                    contentBlocks.clear();
                    contentBlocks.addAll(thinking);
                    contentBlocks.addAll(other);
                    contentBlocks.addAll(toolUse);
                } else if (Intrinsics.areEqual(role, "user")) {
                    List $this$any$iv = contentBlocks;
                    if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                        Iterator it5 = $this$any$iv.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                Object element$iv = it5.next();
                                JSONObject it6 = (JSONObject) element$iv;
                                if (Intrinsics.areEqual(it6.optString("type"), "tool_result")) {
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
                    if (z) {
                        List $this$filter$iv5 = contentBlocks;
                        Collection destination$iv$iv4 = new ArrayList();
                        for (Object element$iv$iv4 : $this$filter$iv5) {
                            JSONObject it7 = (JSONObject) element$iv$iv4;
                            Iterable $this$filter$iv6 = $this$filter$iv5;
                            if (Intrinsics.areEqual(it7.optString("type"), "tool_result")) {
                                destination$iv$iv4.add(element$iv$iv4);
                            }
                            $this$filter$iv5 = $this$filter$iv6;
                        }
                        List results = (List) destination$iv$iv4;
                        List $this$filter$iv7 = contentBlocks;
                        Collection destination$iv$iv5 = new ArrayList();
                        for (Object element$iv$iv5 : $this$filter$iv7) {
                            JSONObject it8 = (JSONObject) element$iv$iv5;
                            Iterable $this$filter$iv8 = $this$filter$iv7;
                            if (!Intrinsics.areEqual(it8.optString("type"), "tool_result")) {
                                destination$iv$iv5.add(element$iv$iv5);
                            }
                            $this$filter$iv7 = $this$filter$iv8;
                        }
                        List rest = (List) destination$iv$iv5;
                        contentBlocks.clear();
                        contentBlocks.addAll(results);
                        contentBlocks.addAll(rest);
                    }
                }
                JSONObject merged = new JSONObject();
                merged.put("role", role);
                List $this$map$iv = contentBlocks;
                Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    JSONObject it9 = (JSONObject) item$iv$iv;
                    destination$iv$iv6.add(it9);
                }
                merged.put("content", new JSONArray(destination$iv$iv6));
                result.put(merged);
            } else {
                result.put(current);
            }
            i = j;
            jSONArray = messages;
        }
        return result;
    }

    private final void collectContentBlocks(JSONObject msg, List<JSONObject> out) throws JSONException {
        Object content = msg.opt("content");
        if (content instanceof JSONArray) {
            int length = ((JSONArray) content).length();
            for (int k = 0; k < length; k++) {
                JSONObject jSONObject = ((JSONArray) content).getJSONObject(k);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                out.add(jSONObject);
            }
            return;
        }
        if (content instanceof String) {
            JSONObject $this$collectContentBlocks_u24lambda_u2431 = new JSONObject();
            $this$collectContentBlocks_u24lambda_u2431.put("type", "text");
            $this$collectContentBlocks_u24lambda_u2431.put("text", content);
            out.add($this$collectContentBlocks_u24lambda_u2431);
        }
    }

    private final void injectMessageCacheControl(JSONArray messages) throws JSONException {
        int userCount = 0;
        int i = messages.length();
        while (true) {
            i--;
            if (-1 < i) {
                JSONObject msg = messages.getJSONObject(i);
                if (Intrinsics.areEqual(msg.getString("role"), "user")) {
                    userCount++;
                    if (userCount <= 2) {
                        Object content = msg.opt("content");
                        if ((content instanceof JSONArray) && ((JSONArray) content).length() > 0) {
                            JSONObject lastBlock = ((JSONArray) content).getJSONObject(((JSONArray) content).length() - 1);
                            lastBlock.put("cache_control", ephemeralCacheControl());
                        }
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    /* JADX INFO: compiled from: AnthropicProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/provider/anthropic/AnthropicProvider$OffThinking;", "", "<init>", "(Ljava/lang/String;I)V", "OMIT", "DISABLED", "BETWEEN_TOOLS", "LOW_EFFORT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum OffThinking {
        OMIT,
        DISABLED,
        BETWEEN_TOOLS,
        LOW_EFFORT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<OffThinking> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AnthropicProvider.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/provider/anthropic/AnthropicProvider$Companion;", "", "<init>", "()V", "parseClaudeVersion", "Lkotlin/Pair;", "", "modelId", "", "modelRejectsTemperature", "", "modelUsesAdaptiveThinking", "offThinking", "Lcom/openminis/app/provider/anthropic/AnthropicProvider$OffThinking;", "supportsThinking", "thinkingBudget", "maxTokens", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "thinkingEffort", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: AnthropicProvider.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ThinkingLevel.values().length];
                try {
                    iArr[ThinkingLevel.OFF.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ThinkingLevel.LOW.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ThinkingLevel.MEDIUM.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ThinkingLevel.HIGH.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ThinkingLevel.XHIGH.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[ThinkingLevel.MAX.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[ThinkingLevel.ULTRA.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final Pair<Integer, Integer> parseClaudeVersion(String modelId) {
            Integer intOrNull;
            String lower = modelId.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
            int claudeAt = StringsKt.indexOf$default(lower, "claude", 0, false, 6, (Object) null);
            if (claudeAt < 0) {
                return null;
            }
            String afterClaude = lower.substring(claudeAt + 6);
            Intrinsics.checkNotNullExpressionValue(afterClaude, "substring(...)");
            Regex regex = new Regex("[-/]?(\\d+)(?:[-.](\\d{1,2}))?(?:$|[^0-9])");
            MatchResult match = Regex.find$default(regex, afterClaude, 0, 2, (Object) null);
            if (match == null || (intOrNull = StringsKt.toIntOrNull((String) match.getGroupValues().get(1))) == null) {
                return null;
            }
            int major = intOrNull.intValue();
            Integer intOrNull2 = StringsKt.toIntOrNull((String) match.getGroupValues().get(2));
            int minor = intOrNull2 != null ? intOrNull2.intValue() : 0;
            return TuplesKt.to(Integer.valueOf(major), Integer.valueOf(minor));
        }

        public final boolean modelRejectsTemperature(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Pair<Integer, Integer> claudeVersion = parseClaudeVersion(modelId);
            if (claudeVersion == null) {
                return false;
            }
            int major = ((Number) claudeVersion.component1()).intValue();
            int minor = ((Number) claudeVersion.component2()).intValue();
            return major > 4 || (major == 4 && minor >= 6);
        }

        public final boolean modelUsesAdaptiveThinking(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Pair<Integer, Integer> claudeVersion = parseClaudeVersion(modelId);
            if (claudeVersion == null) {
                return false;
            }
            int major = ((Number) claudeVersion.component1()).intValue();
            int minor = ((Number) claudeVersion.component2()).intValue();
            return major > 4 || (major == 4 && minor >= 6);
        }

        public final OffThinking offThinking(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Pair<Integer, Integer> claudeVersion = parseClaudeVersion(modelId);
            if (claudeVersion == null) {
                return OffThinking.OMIT;
            }
            int major = ((Number) claudeVersion.component1()).intValue();
            int minor = ((Number) claudeVersion.component2()).intValue();
            if (major < 4 || (major == 4 && minor < 6)) {
                return OffThinking.OMIT;
            }
            if (major == 4) {
                return OffThinking.DISABLED;
            }
            if (major == 5) {
                String lowerCase = modelId.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default(lowerCase, "sonnet", false, 2, (Object) null)) {
                    if (minor == 0) {
                        return OffThinking.DISABLED;
                    }
                    if (minor == 5) {
                        return OffThinking.BETWEEN_TOOLS;
                    }
                }
            }
            return OffThinking.LOW_EFFORT;
        }

        public final boolean supportsThinking(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Pair<Integer, Integer> claudeVersion = parseClaudeVersion(modelId);
            if (claudeVersion == null) {
                return false;
            }
            int major = ((Number) claudeVersion.component1()).intValue();
            int minor = ((Number) claudeVersion.component2()).intValue();
            return major > 4 || major == 4 || (major == 3 && minor >= 7);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final int thinkingBudget(int maxTokens, ThinkingLevel level) throws NoWhenBranchMatchedException {
            int cap;
            Intrinsics.checkNotNullParameter(level, "level");
            switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                case 1:
                    cap = 0;
                    break;
                case 2:
                    cap = 8192;
                    break;
                case 3:
                    cap = 32768;
                    break;
                case OLayer.INNER /* 4 */:
                    cap = Math.min(maxTokens, 65536);
                    break;
                case OLayer.ACCENT /* 5 */:
                case 6:
                case 7:
                    cap = maxTokens;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            int clamped = Math.min(cap, maxTokens);
            return (clamped < maxTokens || maxTokens <= 1) ? clamped : maxTokens - 1;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final String thinkingEffort(ThinkingLevel level) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(level, "level");
            switch (WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
                case 1:
                case 2:
                    return "low";
                case 3:
                    return "medium";
                case OLayer.INNER /* 4 */:
                    return "high";
                case OLayer.ACCENT /* 5 */:
                case 6:
                case 7:
                    return "max";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request buildRequest(String bodyStr, JSONObject body) {
        String it = StringsKt.trimEnd(this.basePath, new char[]{'/'});
        if (StringsKt.endsWith$default(it, "/v1", false, 2, (Object) null)) {
            it = StringsKt.trimEnd(StringsKt.dropLast(it, 3), new char[]{'/'});
        }
        Request.Builder builder = new Request.Builder().url(it + "/v1/messages").post(RequestBody.Companion.create(bodyStr, MediaType.Companion.get("application/json"))).header("anthropic-version", "2023-06-01").header("content-type", "application/json");
        List betaFlags = new ArrayList();
        if (this.isOAuth) {
            betaFlags.addAll(CollectionsKt.listOf(new String[]{"claude-code-20250219", "oauth-2025-04-20", "interleaved-thinking-2025-05-14", "prompt-caching-scope-2026-01-05", "effort-2025-11-24", "context-management-2025-06-27", "extended-cache-ttl-2025-04-11"}));
        } else if (body.has("thinking")) {
            JSONObject jSONObjectOptJSONObject = body.optJSONObject("thinking");
            boolean isAdaptive = Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("type") : null, "adaptive");
            if (isAdaptive) {
                betaFlags.add("effort-2025-11-24");
            } else {
                betaFlags.add("interleaved-thinking-2025-05-14");
            }
        }
        if (this.enhancedCache && !this.isOAuth) {
            betaFlags.add("extended-cache-ttl-2025-04-11");
        }
        if (!betaFlags.isEmpty()) {
            builder.header("anthropic-beta", CollectionsKt.joinToString$default(betaFlags, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (this.isOAuth) {
            builder.header("User-Agent", "claude-cli/2.1.280 (external, cli)");
            builder.header("X-Stainless-Lang", "js");
            builder.header("X-Stainless-Package-Version", "0.106.0");
            builder.header("X-Stainless-OS", "Linux");
            builder.header("X-Stainless-Arch", "arm64");
            builder.header("X-Stainless-Runtime", "node");
            builder.header("X-Stainless-Runtime-Version", "v24.18.0");
            builder.header("X-Stainless-Retry-Count", "0");
            builder.header("X-Stainless-Timeout", "600");
            builder.header("X-App", "cli");
            builder.header("Anthropic-Dangerous-Direct-Browser-Access", "true");
        }
        if (this.isOAuth) {
            builder.header("Authorization", "Bearer " + this.apiKey);
        } else {
            if (this.apiKey.length() == 0) {
                Unit unit = Unit.INSTANCE;
            } else if (this.isCustomEndpoint) {
                builder.header("Authorization", "Bearer " + this.apiKey);
            } else {
                builder.header("x-api-key", this.apiKey);
            }
        }
        UserAgentOverrideKt.applyUserAgentOverride(builder, this.customUserAgent, this.isOAuth ? null : MinisUserAgent.INSTANCE.getDEFAULT());
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMResponse parseResponse(JSONObject json) throws JSONException {
        JSONArray content = json.optJSONArray("content");
        StringBuilder $this$parseResponse_u24lambda_u2433 = new StringBuilder();
        if (content != null) {
            int length = content.length();
            for (int i = 0; i < length; i++) {
                JSONObject block = content.getJSONObject(i);
                Intrinsics.checkNotNull(block);
                if (Intrinsics.areEqual(JsonExtKt.safeOptString(block, "type", ""), "text")) {
                    $this$parseResponse_u24lambda_u2433.append(JsonExtKt.safeOptString(block, "text", ""));
                }
            }
        }
        String text = $this$parseResponse_u24lambda_u2433.toString();
        String strSafeOptString = JsonExtKt.safeOptString(json, "stop_reason", "");
        if (strSafeOptString.length() == 0) {
            strSafeOptString = null;
        }
        String stopReason = strSafeOptString;
        JSONObject it = json.optJSONObject("usage");
        LLMUsage usage = it != null ? parseUsage(it) : null;
        return new LLMResponse(text, stopReason, usage, (List) null, 8, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMUsage parseUsage(JSONObject json) {
        return ProviderUsageParser.INSTANCE.anthropic(json).toLLMUsage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLMError mapHttpError(int statusCode, String body) {
        String str;
        String errorMessage;
        String strSafeOptString;
        String errorType = "error";
        switch (statusCode) {
            case 401:
            case 403:
                return new LLMError.InvalidApiKey((String) null, 1, (DefaultConstructorMarker) null);
            case 402:
            default:
                if (statusCode == 429) {
                    return new LLMError.RateLimited();
                }
                try {
                    JSONObject json = new JSONObject(body);
                    JSONObject error = json.optJSONObject("error");
                    if (error != null && (strSafeOptString = JsonExtKt.safeOptString(error, "type", "")) != null) {
                        errorType = strSafeOptString;
                    }
                    if (error == null || (errorMessage = JsonExtKt.safeOptString(error, "message", "")) == null) {
                        errorMessage = body;
                    }
                    str = "[" + errorType + "] " + errorMessage;
                    break;
                } catch (Exception e) {
                    str = "HTTP " + statusCode + ": " + StringsKt.take(body, 500);
                }
                String message = str;
                Set transientCodes = SetsKt.setOf(new Integer[]{500, 502, 503, 504, 529});
                if (transientCodes.contains(Integer.valueOf(statusCode))) {
                    return new LLMError.TransientError(message, Integer.valueOf(statusCode));
                }
                return new LLMError.ProviderError(message, Integer.valueOf(statusCode));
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
