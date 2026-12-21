package com.openminis.app.debug;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonObject;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderMutationMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\"H\u0002J\u0017\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0002\u0010'J\u0018\u0010(\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*H\u0002¨\u0006+"}, d2 = {"Lcom/openminis/app/debug/ProviderMutationMethods;", "", "<init>", "()V", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "context", "Landroid/content/Context;", "instancesCreate", "Lorg/json/JSONObject;", "params", "instancesUpdate", "instancesDelete", "instancesTest", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "instanceToJson", "inst", "Lcom/openminis/app/data/model/ProviderInstance;", "modelsAdd", "modelsUpdate", "modelsDelete", "modelsRefresh", "modelsSetAgentLoop", "entryToJson", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "groupsCreate", "groupsUpdate", "groupsDelete", "groupsSetDefault", "groupsSetAgentLoop", "parseStrategy", "Lcom/openminis/app/data/model/RoutingStrategy;", "s", "", "parseFallback", "Lcom/openminis/app/data/model/FallbackStrategy;", "contextLimitParam", "", "(Lorg/json/JSONObject;)Ljava/lang/Integer;", "groupToJson", "group", "Lcom/openminis/app/data/model/ModelGroup;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderMutationMethods {
    public static final int $stable = 0;
    public static final ProviderMutationMethods INSTANCE = new ProviderMutationMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.ProviderMutationMethods$modelsRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ProviderMutationMethods", f = "ProviderMutationMethods.kt", i = {0, 0, 0, 0, 0}, l = {434}, m = "modelsRefresh", n = {"repo", "instanceId", "before", "outcome", "start"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderMutationMethods.this.modelsRefresh(null, null, (Continuation) this);
        }
    }

    private ProviderMutationMethods() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProviderRepository repo(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp.getProviderRepository();
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    public final JSONObject instancesCreate(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("providerType", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'providerType' param");
        }
        String typeRaw = strOptString;
        try {
            Intrinsics.checkNotNull(typeRaw);
            ProviderType type = ProviderType.valueOf(typeRaw);
            String strOptString2 = params.optString("label", "");
            if (strOptString2.length() == 0) {
                throw new RPCException(-32602, "Missing 'label' param");
            }
            String label = strOptString2;
            String strOptString3 = params.optString("credentialType", "apiKey");
            if (strOptString3.length() == 0) {
                strOptString3 = "apiKey";
            }
            String credTypeStr = strOptString3;
            try {
                Intrinsics.checkNotNull(credTypeStr);
                ProviderCredential credentialType = ProviderCredential.valueOf(credTypeStr);
                String strOptString4 = params.optString("customBaseURL", "");
                String str = null;
                if (strOptString4.length() == 0) {
                    strOptString4 = null;
                }
                String customBaseURL = strOptString4;
                boolean appendV1Suffix = params.optBoolean("appendV1Suffix", true);
                boolean isEnabled = params.optBoolean("isEnabled", true);
                boolean useResponsesAPI = params.optBoolean("useResponsesAPI", false);
                boolean seedBuiltInModels = params.optBoolean("seedBuiltInModels", true);
                if (customBaseURL != null && type != ProviderType.openAI) {
                    throw new RPCException(-32602, "customBaseURL only supported for providerType=openAI");
                }
                String strOptString5 = params.optString("customUserAgent", "");
                if (strOptString5.length() == 0) {
                    strOptString5 = null;
                }
                String customUserAgent = strOptString5;
                if (customUserAgent != null && credentialType != ProviderCredential.apiKey) {
                    throw new RPCException(-32602, "Custom User-Agent is only supported for third-party API-key providers. OAuth providers (Anthropic/Codex) use their own authentication UA and cannot be overridden.");
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNull(label);
                ProviderInstance instance = new ProviderInstance(string, label, type, credentialType, isEnabled, 0L, customBaseURL, appendV1Suffix, customUserAgent, useResponsesAPI, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 7200, (DefaultConstructorMarker) null);
                repo.addInstance(instance);
                if (!seedBuiltInModels) {
                    for (ModelEntry entry : CollectionsKt.toList(repo.entriesFor(instance.getId()))) {
                        repo.removeEntry(entry.getId());
                    }
                }
                String strOptString6 = params.optString("apiKey", "");
                if (strOptString6.length() == 0) {
                    strOptString6 = null;
                }
                String apiKey = strOptString6;
                String strOptString7 = params.optString("oauthToken", "");
                if (!(strOptString7.length() == 0)) {
                    str = strOptString7;
                }
                String oauthToken = str;
                String secret = apiKey == null ? oauthToken : apiKey;
                if (secret != null) {
                    repo.saveApiKey(instance.getId(), secret);
                }
                JSONObject jSONObjectPut = new JSONObject().put("instance", instanceToJson(repo, instance));
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            } catch (Exception e) {
                throw new RPCException(-32602, "Unknown credentialType: " + credTypeStr);
            }
        } catch (Exception e2) {
            throw new RPCException(-32602, "Unknown providerType: " + typeRaw);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0093, code lost:
    
        if (r10.equals("chat_completions") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
    
        if (r10.equals("imagesGenerations") != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        if (r10.equals("images_generations") != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
    
        r8 = com.openminis.app.data.model.ImageEndpointMode.imagesGenerations;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
    
        if (r10.equals("chatCompletions") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bd, code lost:
    
        r8 = com.openminis.app.data.model.ImageEndpointMode.chatCompletions;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject instancesUpdate(Context context, JSONObject params) throws JSONException, RPCException {
        String customUserAgent;
        ImageEndpointMode imageEndpointMode;
        String customBaseURL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("instanceId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'instanceId' param");
        }
        String id = strOptString;
        Intrinsics.checkNotNull(id);
        ProviderInstance current = repo.instance(id);
        if (current == null) {
            throw new RPCException(-32602, "Instance not found: " + id);
        }
        if (!params.has("customUserAgent")) {
            customUserAgent = current.getCustomUserAgent();
        } else {
            if (current.getCredentialType() != ProviderCredential.apiKey) {
                throw new RPCException(-32602, "Custom User-Agent is only supported for third-party API-key providers. OAuth providers (Anthropic/Codex) use their own authentication UA and cannot be overridden.");
            }
            if (params.isNull("customUserAgent")) {
                customUserAgent = null;
            } else {
                String strOptString2 = params.optString("customUserAgent", "");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                customUserAgent = strOptString2;
            }
        }
        if (params.has("imageEndpointMode")) {
            String raw = params.optString("imageEndpointMode", "");
            if (raw != null) {
                switch (raw.hashCode()) {
                    case -645880417:
                        break;
                    case -388274412:
                        break;
                    case 3005871:
                        if (raw.equals("auto")) {
                            imageEndpointMode = ImageEndpointMode.auto;
                        }
                        break;
                    case 871097539:
                        break;
                    case 1474250160:
                        break;
                }
            }
            throw new RPCException(-32602, "imageEndpointMode must be auto | images_generations | chat_completions (got '" + raw + "')");
        }
        imageEndpointMode = current.getImageEndpointMode();
        String strOptString3 = params.has("label") ? params.optString("label", current.getLabel()) : current.getLabel();
        Intrinsics.checkNotNull(strOptString3);
        if (!params.has("customBaseURL")) {
            customBaseURL = current.getCustomBaseURL();
        } else if (params.isNull("customBaseURL")) {
            customBaseURL = null;
        } else {
            String strOptString4 = params.optString("customBaseURL", "");
            if (strOptString4.length() == 0) {
                strOptString4 = null;
            }
            customBaseURL = strOptString4;
        }
        ProviderInstance updated = ProviderInstance.copy$default(current, (String) null, strOptString3, (ProviderType) null, (ProviderCredential) null, params.has("isEnabled") ? params.optBoolean("isEnabled", current.isEnabled()) : current.isEnabled(), 0L, customBaseURL, params.has("appendV1Suffix") ? params.optBoolean("appendV1Suffix", current.getAppendV1Suffix()) : current.getAppendV1Suffix(), customUserAgent, params.has("useResponsesAPI") ? params.optBoolean("useResponsesAPI", current.getUseResponsesAPI()) : current.getUseResponsesAPI(), imageEndpointMode, (!params.has("imageEndpointMode") || imageEndpointMode == ImageEndpointMode.auto) ? current.getImageEndpointResolved() : null, false, 4141, (Object) null);
        repo.updateInstance(updated);
        if (params.has("apiKey")) {
            String v = params.optString("apiKey", "");
            Intrinsics.checkNotNull(v);
            if (v.length() == 0) {
                repo.deleteApiKey(id);
            } else {
                repo.saveApiKey(id, v);
            }
        }
        if (params.has("oauthToken")) {
            String v2 = params.optString("oauthToken", "");
            Intrinsics.checkNotNull(v2);
            if (v2.length() == 0) {
                repo.deleteApiKey(id);
            } else {
                repo.saveApiKey(id, v2);
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("instance", instanceToJson(repo, updated));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject instancesDelete(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("instanceId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'instanceId' param");
        }
        String id = strOptString;
        if (!params.optBoolean("confirm", false)) {
            throw new RPCException(-32602, "Pass confirm=true to delete an instance");
        }
        Intrinsics.checkNotNull(id);
        if (repo.instance(id) == null) {
            throw new RPCException(-32602, "Instance not found: " + id);
        }
        int priorEntryCount = repo.entriesFor(id).size();
        repo.removeInstance(id);
        JSONObject $this$instancesDelete_u24lambda_u2411 = new JSONObject();
        $this$instancesDelete_u24lambda_u2411.put("instanceId", id);
        $this$instancesDelete_u24lambda_u2411.put("deletedModelEntries", priorEntryCount);
        $this$instancesDelete_u24lambda_u2411.put("deleted", true);
        return $this$instancesDelete_u24lambda_u2411;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ProviderMutationMethods$instancesTest$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderMutationMethods.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ProviderMutationMethods$instancesTest$2", f = "ProviderMutationMethods.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ JSONObject $params;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.debug.ProviderMutationMethods$instancesTest$2$WhenMappings */
        /* JADX INFO: compiled from: ProviderMutationMethods.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderType.values().length];
                try {
                    iArr[ProviderType.anthropic.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ProviderType.gemini.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ProviderType.openAI.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[ProviderType.openAIResponses.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[ProviderType.openRouter.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[ProviderType.xAI.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[ProviderType.kimiCode.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                try {
                    iArr[ProviderType.githubCopilot.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                }
                try {
                    iArr[ProviderType.antigravity.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                }
                try {
                    iArr[ProviderType.unsupported.ordinal()] = 10;
                } catch (NoSuchFieldError e10) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, JSONObject jSONObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$params = jSONObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$params, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws JSONException, NoWhenBranchMatchedException, RPCException {
            JSONObject $this$invokeSuspend_u24lambda_u241;
            String strString;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ProviderRepository repo = ProviderMutationMethods.INSTANCE.repo(this.$context);
                    String str = "";
                    String strOptString = this.$params.optString("instanceId", "");
                    if (strOptString.length() == 0) {
                        throw new RPCException(-32602, "Missing 'instanceId' param");
                    }
                    String id = strOptString;
                    Intrinsics.checkNotNull(id);
                    ProviderInstance instance = repo.instance(id);
                    if (instance == null) {
                        throw new RPCException(-32602, "Instance not found: " + id);
                    }
                    int timeoutMs = RangesKt.coerceIn(this.$params.optInt("timeoutMs", 10000), 1000, 30000);
                    String baseURL = instance.getEffectiveBaseURL();
                    if (baseURL == null) {
                        switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
                            case 1:
                                baseURL = "https://api.anthropic.com";
                                break;
                            case 2:
                                baseURL = "https://generativelanguage.googleapis.com";
                                break;
                            case 3:
                            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                                baseURL = "https://api.openai.com/v1";
                                break;
                            case 5:
                                baseURL = "https://openrouter.ai/api/v1";
                                break;
                            case 6:
                                baseURL = "https://api.x.ai/v1";
                                break;
                            case 7:
                                baseURL = "https://api.kimi.com/coding/v1";
                                break;
                            case 8:
                                baseURL = "https://api.githubcopilot.com";
                                break;
                            case 9:
                            case 10:
                                baseURL = "";
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
                        case 1:
                            baseURL = baseURL + "/v1/models";
                            break;
                        case 2:
                            String strLoadApiKey = repo.loadApiKey(id);
                            if (strLoadApiKey == null) {
                                strLoadApiKey = "";
                            }
                            baseURL = baseURL + "/v1beta/models?key=" + strLoadApiKey;
                            break;
                        case 3:
                        case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                            baseURL = !StringsKt.endsWith$default(baseURL, "/v1", false, 2, (Object) null) ? baseURL + "/v1/models" : baseURL + "/models";
                            break;
                        case 5:
                            baseURL = baseURL + "/models";
                            break;
                        case 6:
                            baseURL = !StringsKt.endsWith$default(baseURL, "/v1", false, 2, (Object) null) ? baseURL + "/v1/models" : baseURL + "/models";
                            break;
                        case 7:
                            baseURL = !StringsKt.endsWith$default(baseURL, "/v1", false, 2, (Object) null) ? baseURL + "/v1/models" : baseURL + "/models";
                            break;
                        case 8:
                            baseURL = baseURL + "/models";
                            break;
                        case 9:
                        case 10:
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    String probeURL = baseURL;
                    OkHttpClient client = new OkHttpClient.Builder().connectTimeout(timeoutMs, TimeUnit.MILLISECONDS).readTimeout(timeoutMs, TimeUnit.MILLISECONDS).build();
                    Request.Builder builder = new Request.Builder().url(probeURL).get();
                    String key = repo.loadApiKey(id);
                    switch (WhenMappings.$EnumSwitchMapping$0[instance.getProviderType().ordinal()]) {
                        case 1:
                            String str2 = key;
                            if (!(str2 == null || str2.length() == 0)) {
                                builder.header("x-api-key", key).header("anthropic-version", "2023-06-01");
                            }
                            break;
                        case 2:
                        case 8:
                        case 9:
                        case 10:
                            break;
                        case 3:
                        case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                            String str3 = key;
                            if (!(str3 == null || str3.length() == 0)) {
                                builder.header("Authorization", "Bearer " + key);
                            }
                            break;
                        case 5:
                            String str4 = key;
                            if (!(str4 == null || str4.length() == 0)) {
                                builder.header("Authorization", "Bearer " + key);
                            }
                            break;
                        case 6:
                            String str5 = key;
                            if (!(str5 == null || str5.length() == 0)) {
                                builder.header("Authorization", "Bearer " + key);
                            }
                            break;
                        case 7:
                            String str6 = key;
                            if (!(str6 == null || str6.length() == 0)) {
                                builder.header("Authorization", "Bearer " + key);
                            }
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    long start = System.currentTimeMillis();
                    try {
                        Response resp = client.newCall(builder.build()).execute();
                        boolean ok = resp.isSuccessful();
                        long latency = System.currentTimeMillis() - start;
                        ResponseBody responseBodyBody = resp.body();
                        if (responseBodyBody != null && (strString = responseBodyBody.string()) != null) {
                            str = strString;
                        }
                        String bodyStr = str;
                        resp.close();
                        int length = -1;
                        try {
                            JSONObject obj2 = new JSONObject(bodyStr);
                            JSONArray jSONArrayOptJSONArray = obj2.optJSONArray("data");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = obj2.optJSONArray("models");
                            }
                            JSONArray arr = jSONArrayOptJSONArray;
                            if (arr != null) {
                                length = arr.length();
                            }
                            break;
                        } catch (Exception e) {
                        }
                        int modelCount = length;
                        $this$invokeSuspend_u24lambda_u241 = new JSONObject();
                        boolean ok2 = ok;
                        $this$invokeSuspend_u24lambda_u241.put("ok", ok2);
                        $this$invokeSuspend_u24lambda_u241.put("httpStatus", resp.code());
                        $this$invokeSuspend_u24lambda_u241.put("latencyMs", latency);
                        if (modelCount >= 0) {
                            $this$invokeSuspend_u24lambda_u241.put("reachableModelCount", modelCount);
                        }
                        $this$invokeSuspend_u24lambda_u241.put("error", JSONObject.NULL);
                        break;
                    } catch (Exception e2) {
                        $this$invokeSuspend_u24lambda_u241 = new JSONObject();
                        $this$invokeSuspend_u24lambda_u241.put("ok", false);
                        $this$invokeSuspend_u24lambda_u241.put("httpStatus", JSONObject.NULL);
                        $this$invokeSuspend_u24lambda_u241.put("latencyMs", System.currentTimeMillis() - start);
                        JSONObject $this$invokeSuspend_u24lambda_u243_u24lambda_u242 = new JSONObject();
                        $this$invokeSuspend_u24lambda_u243_u24lambda_u242.put("code", "network");
                        String message = e2.getMessage();
                        if (message == null) {
                            message = e2.getClass().getSimpleName();
                        }
                        $this$invokeSuspend_u24lambda_u243_u24lambda_u242.put("message", message);
                        Unit unit = Unit.INSTANCE;
                        $this$invokeSuspend_u24lambda_u241.put("error", $this$invokeSuspend_u24lambda_u243_u24lambda_u242);
                    }
                    return $this$invokeSuspend_u24lambda_u241;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object instancesTest(Context context, JSONObject params, Continuation<? super JSONObject> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, params, null), continuation);
    }

    private final JSONObject instanceToJson(ProviderRepository repo, ProviderInstance inst) throws JSONException {
        int count$iv;
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        Iterable $this$count$iv = cfg.getModelEntries();
        boolean z = false;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                ModelEntry it = (ModelEntry) element$iv;
                if (Intrinsics.areEqual(it.getProviderInstanceId(), inst.getId()) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int entryCount = count$iv;
        JSONObject $this$instanceToJson_u24lambda_u2413 = new JSONObject();
        $this$instanceToJson_u24lambda_u2413.put("id", inst.getId());
        $this$instanceToJson_u24lambda_u2413.put("label", inst.getLabel());
        $this$instanceToJson_u24lambda_u2413.put("providerType", inst.getProviderType().name());
        $this$instanceToJson_u24lambda_u2413.put("credentialType", inst.getCredentialType().name());
        $this$instanceToJson_u24lambda_u2413.put("isEnabled", inst.isEnabled());
        Object customBaseURL = inst.getCustomBaseURL();
        if (customBaseURL == null) {
            customBaseURL = JSONObject.NULL;
        }
        $this$instanceToJson_u24lambda_u2413.put("customBaseURL", customBaseURL);
        $this$instanceToJson_u24lambda_u2413.put("appendV1Suffix", inst.getAppendV1Suffix());
        $this$instanceToJson_u24lambda_u2413.put("useResponsesAPI", inst.getUseResponsesAPI());
        Object customUserAgent = inst.getCustomUserAgent();
        if (customUserAgent == null) {
            customUserAgent = JSONObject.NULL;
        }
        $this$instanceToJson_u24lambda_u2413.put("customUserAgent", customUserAgent);
        $this$instanceToJson_u24lambda_u2413.put("createdAt", inst.getCreatedAt());
        String strLoadApiKey = repo.loadApiKey(inst.getId());
        if (strLoadApiKey != null) {
            if (strLoadApiKey.length() > 0) {
                z = true;
            }
        }
        $this$instanceToJson_u24lambda_u2413.put("hasCredential", z);
        $this$instanceToJson_u24lambda_u2413.put("modelEntryCount", entryCount);
        return $this$instanceToJson_u24lambda_u2413;
    }

    public final JSONObject modelsAdd(Context context, JSONObject params) throws RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("instanceId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'instanceId' param");
        }
        String instanceId = strOptString;
        Intrinsics.checkNotNull(instanceId);
        ProviderInstance instance = repo.instance(instanceId);
        if (instance == null) {
            throw new RPCException(-32602, "Instance not found: " + instanceId);
        }
        String strOptString2 = params.optString("modelId", "");
        if (strOptString2.length() == 0) {
            throw new RPCException(-32602, "Missing 'modelId' param");
        }
        String modelId = strOptString2;
        String strOptString3 = params.optString("displayName", "");
        if (strOptString3.length() == 0) {
            Intrinsics.checkNotNull(modelId);
            strOptString3 = StringsKt.trim(CollectionsKt.joinToString$default(StringsKt.split$default(modelId, new char[]{'-', '_', '/'}, false, 0, 6, (Object) null), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.ProviderMutationMethods$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ProviderMutationMethods.modelsAdd$lambda$18$lambda$17((String) obj);
                }
            }, 30, (Object) null)).toString();
        }
        String displayName = strOptString3;
        Integer contextWindow = (!params.has("contextWindow") || params.isNull("contextWindow")) ? null : Integer.valueOf(params.optInt("contextWindow"));
        Integer maxOut = (!params.has("maxOutputTokens") || params.isNull("maxOutputTokens")) ? null : Integer.valueOf(params.optInt("maxOutputTokens"));
        Boolean supportsReasoning = (!params.has("supportsReasoning") || params.isNull("supportsReasoning")) ? null : Boolean.valueOf(params.optBoolean("supportsReasoning"));
        List inputModalities = new ArrayList();
        if (params.optBoolean("supportsImageInput", false)) {
            inputModalities.add("image");
        }
        if (params.optBoolean("supportsAudioInput", false)) {
            inputModalities.add("audio");
        }
        if (params.optBoolean("supportsVideoInput", false)) {
            inputModalities.add("video");
        }
        if (params.optBoolean("supportsPDFInput", false)) {
            inputModalities.add("pdf");
        }
        List outputModalities = new ArrayList();
        if (params.optBoolean("supportsImageOutput", false)) {
            outputModalities.add("image");
        }
        Intrinsics.checkNotNull(modelId);
        Intrinsics.checkNotNull(displayName);
        LLMModel model = new LLMModel(modelId, displayName, instance.getProviderType().getDisplayName(), contextWindow, maxOut, (Boolean) null, supportsReasoning, (String) null, (List) null, (Boolean) null, !inputModalities.isEmpty() ? inputModalities : null, !outputModalities.isEmpty() ? outputModalities : null, (String) null, (List) null, 13216, (DefaultConstructorMarker) null);
        ModelEntry entry = new ModelEntry(instanceId, model, (ModelOverrides) null, true, false, (String) null, (Long) null, (Long) null, 244, (DefaultConstructorMarker) null);
        repo.addEntry(entry);
        return entryToJson(entry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence modelsAdd$lambda$18$lambda$17(String piece) {
        String string;
        Intrinsics.checkNotNullParameter(piece, "piece");
        if (piece.length() == 0) {
            string = "";
        } else {
            if (piece.length() > 0) {
                StringBuilder sb = new StringBuilder();
                char it = piece.charAt(0);
                String strValueOf = String.valueOf(it);
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                StringBuilder sbAppend = sb.append((Object) upperCase);
                String strSubstring = piece.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = sbAppend.append(strSubstring).toString();
            } else {
                string = piece;
            }
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    public final JSONObject modelsUpdate(Context context, JSONObject params) throws RPCException {
        Object element$iv;
        LLMModel newModel;
        String displayName;
        Integer maxOutputTokens;
        Integer contextWindow;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("entryId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'entryId' param");
        }
        String entryId = strOptString;
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        Iterable $this$firstOrNull$iv = cfg.getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), entryId));
        ModelEntry current = (ModelEntry) element$iv;
        if (current == null) {
            throw new RPCException(-32602, "Entry not found: " + entryId);
        }
        if (params.has("modelId") && !current.isCustom()) {
            throw new RPCException(-32602, "built-in model ID is immutable");
        }
        if (params.has("modelId")) {
            String mid = params.optString("modelId", current.getBaseModel().getId());
            LLMModel baseModel = current.getBaseModel();
            Intrinsics.checkNotNull(mid);
            newModel = LLMModel.copy$default(baseModel, mid, (String) null, (String) null, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16382, (Object) null);
        } else {
            newModel = current.getBaseModel();
        }
        ModelOverrides overrides = current.getOverrides();
        if (params.has("displayName")) {
            if (params.isNull("displayName")) {
                displayName = null;
            } else {
                String strOptString2 = params.optString("displayName", "");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                displayName = strOptString2;
            }
        } else {
            displayName = current.getOverrides().getDisplayName();
        }
        if (params.has("maxOutputTokens")) {
            if (params.isNull("maxOutputTokens")) {
                maxOutputTokens = null;
            } else {
                Integer numValueOf = Integer.valueOf(params.optInt("maxOutputTokens"));
                int it3 = numValueOf.intValue();
                int it4 = it3 > 0 ? 1 : 0;
                if (it4 != 0) {
                    maxOutputTokens = numValueOf;
                } else {
                    maxOutputTokens = null;
                }
            }
        } else {
            maxOutputTokens = current.getOverrides().getMaxOutputTokens();
        }
        if (params.has("contextWindow")) {
            if (params.isNull("contextWindow")) {
                contextWindow = null;
            } else {
                Integer numValueOf2 = Integer.valueOf(params.optInt("contextWindow"));
                int it5 = numValueOf2.intValue();
                int it6 = it5 > 0 ? 1 : 0;
                if (it6 != 0) {
                    contextWindow = numValueOf2;
                } else {
                    contextWindow = null;
                }
            }
        } else {
            contextWindow = current.getOverrides().getContextWindow();
        }
        ModelOverrides newOverrides = ModelOverrides.copy$default(overrides, displayName, maxOutputTokens, contextWindow, (Boolean) null, (List) null, (List) null, (ThinkingLevel) null, (Double) null, (Double) null, (Map) null, (JsonObject) null, 2040, (Object) null);
        boolean newHidden = params.has("isHidden") ? params.optBoolean("isHidden", current.isHidden()) : current.isHidden();
        ModelEntry updated = ModelEntry.copy$default(current, (String) null, newModel, newOverrides, false, newHidden, (String) null, (Long) null, (Long) null, 233, (Object) null);
        repo.updateEntry(updated);
        return entryToJson(updated);
    }

    public final JSONObject modelsDelete(Context context, JSONObject params) throws JSONException, RPCException {
        Object element$iv;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("entryId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'entryId' param");
        }
        String entryId = strOptString;
        if (!params.optBoolean("confirm", false)) {
            throw new RPCException(-32602, "Pass confirm=true to delete an entry");
        }
        Iterable $this$firstOrNull$iv = ((ProviderConfig) repo.getConfig().getValue()).getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), entryId));
        ModelEntry current = (ModelEntry) element$iv;
        if (current == null) {
            throw new RPCException(-32602, "Entry not found: " + entryId);
        }
        if (!current.isCustom()) {
            throw new RPCException(-32602, "Built-in entries can't be deleted — set isHidden=true via provider.models.update instead");
        }
        Intrinsics.checkNotNull(entryId);
        repo.removeEntry(entryId);
        JSONObject $this$modelsDelete_u24lambda_u2428 = new JSONObject();
        $this$modelsDelete_u24lambda_u2428.put("entryId", entryId);
        $this$modelsDelete_u24lambda_u2428.put("deleted", true);
        return $this$modelsDelete_u24lambda_u2428;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object modelsRefresh(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        long start;
        Object objRefreshModels$default;
        String instanceId;
        Set before;
        ProviderRepository repo;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef outcome;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ProviderRepository repo2 = repo(context);
                    String strOptString = params.optString("instanceId", "");
                    if (strOptString.length() == 0) {
                        throw new RPCException(-32602, "Missing 'instanceId' param");
                    }
                    String instanceId2 = strOptString;
                    Intrinsics.checkNotNull(instanceId2);
                    ProviderInstance instance = repo2.instance(instanceId2);
                    if (instance == null) {
                        throw new RPCException(-32602, "Instance not found: " + instanceId2);
                    }
                    Iterable $this$map$iv = repo2.entriesFor(instanceId2);
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv.add(((ModelEntry) item$iv$iv).getBaseModel().getId());
                    }
                    Set before2 = CollectionsKt.toSet((List) destination$iv$iv);
                    long start2 = System.currentTimeMillis();
                    Ref.ObjectRef outcome2 = new Ref.ObjectRef();
                    boolean zOptBoolean = params.optBoolean("forceRefresh", false);
                    anonymousClass2.L$0 = repo2;
                    anonymousClass2.L$1 = instanceId2;
                    anonymousClass2.L$2 = before2;
                    anonymousClass2.L$3 = outcome2;
                    anonymousClass2.L$4 = outcome2;
                    anonymousClass2.J$0 = start2;
                    anonymousClass2.label = 1;
                    start = start2;
                    objRefreshModels$default = ProviderRepository.refreshModels$default(repo2, instance, zOptBoolean, (Function1) null, anonymousClass2, 4, (Object) null);
                    if (objRefreshModels$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    instanceId = instanceId2;
                    before = before2;
                    repo = repo2;
                    objectRef = outcome2;
                    outcome = objectRef;
                    break;
                    break;
                case 1:
                    long start3 = anonymousClass2.J$0;
                    objectRef = (Ref.ObjectRef) anonymousClass2.L$4;
                    outcome = (Ref.ObjectRef) anonymousClass2.L$3;
                    before = (Set) anonymousClass2.L$2;
                    instanceId = (String) anonymousClass2.L$1;
                    repo = (ProviderRepository) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    start = start3;
                    objRefreshModels$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef.element = objRefreshModels$default;
            Intrinsics.checkNotNull(instanceId);
            Iterable $this$map$iv2 = repo.entriesFor(instanceId);
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                destination$iv$iv2.add(((ModelEntry) item$iv$iv2).getBaseModel().getId());
            }
            Set after = CollectionsKt.toSet((List) destination$iv$iv2);
            int added = SetsKt.minus(after, before).size();
            int disappeared = SetsKt.minus(before, after).size();
            JSONObject $this$modelsRefresh_u24lambda_u2434 = new JSONObject();
            $this$modelsRefresh_u24lambda_u2434.put("instanceId", instanceId);
            $this$modelsRefresh_u24lambda_u2434.put("added", added);
            $this$modelsRefresh_u24lambda_u2434.put("disappeared", disappeared);
            $this$modelsRefresh_u24lambda_u2434.put("total", after.size());
            $this$modelsRefresh_u24lambda_u2434.put("durationMs", System.currentTimeMillis() - start);
            ProviderRepository.ModelRefreshOutcome it = (ProviderRepository.ModelRefreshOutcome) outcome.element;
            if (it != null) {
                $this$modelsRefresh_u24lambda_u2434.put("source", it.getSource().name());
                String e = it.getVendorError();
                if (e != null) {
                    $this$modelsRefresh_u24lambda_u2434.put("vendorError", e);
                }
            }
            return $this$modelsRefresh_u24lambda_u2434;
        } catch (Exception e2) {
            throw new RPCException(-32000, "refreshModels failed: " + e2.getMessage());
        }
    }

    public final JSONObject modelsSetAgentLoop(Context context, JSONObject params) throws JSONException, RPCException {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("entryId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'entryId' param");
        }
        final String entryId = strOptString;
        if (!params.has("inLoop")) {
            throw new RPCException(-32602, "Missing 'inLoop' param");
        }
        boolean want = params.optBoolean("inLoop", false);
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        Iterable $this$none$iv = cfg.getModelEntries();
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    ModelEntry it2 = (ModelEntry) element$iv;
                    if (Intrinsics.areEqual(it2.getId(), entryId)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            throw new RPCException(-32602, "Entry not found: " + entryId);
        }
        List current = CollectionsKt.toMutableList(cfg.getAgentLoopModelEntryIds());
        CollectionsKt.removeAll(current, new Function1() { // from class: com.openminis.app.debug.ProviderMutationMethods$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProviderMutationMethods.modelsSetAgentLoop$lambda$37(entryId, (String) obj));
            }
        });
        if (want) {
            Intrinsics.checkNotNull(entryId);
            current.add(entryId);
        }
        repo.setAgentLoopEntryIds(current);
        JSONObject $this$modelsSetAgentLoop_u24lambda_u2438 = new JSONObject();
        $this$modelsSetAgentLoop_u24lambda_u2438.put("entryId", entryId);
        $this$modelsSetAgentLoop_u24lambda_u2438.put("inLoop", want);
        return $this$modelsSetAgentLoop_u24lambda_u2438;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean modelsSetAgentLoop$lambda$37(String $entryId, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $entryId);
    }

    private final JSONObject entryToJson(ModelEntry entry) throws JSONException {
        LLMModel effective = entry.getModel();
        JSONObject $this$entryToJson_u24lambda_u2439 = new JSONObject();
        $this$entryToJson_u24lambda_u2439.put("id", entry.getId());
        $this$entryToJson_u24lambda_u2439.put("modelId", effective.getId());
        $this$entryToJson_u24lambda_u2439.put("displayName", effective.getDisplayName());
        $this$entryToJson_u24lambda_u2439.put("baseModelDisplayName", entry.getBaseModel().getDisplayName());
        $this$entryToJson_u24lambda_u2439.put("isCustom", entry.isCustom());
        $this$entryToJson_u24lambda_u2439.put("isHidden", entry.isHidden());
        Object supportsReasoning = effective.getSupportsReasoning();
        if (supportsReasoning == null) {
            supportsReasoning = JSONObject.NULL;
        }
        $this$entryToJson_u24lambda_u2439.put("supportsReasoning", supportsReasoning);
        Object contextWindow = effective.getContextWindow();
        if (contextWindow == null) {
            contextWindow = JSONObject.NULL;
        }
        $this$entryToJson_u24lambda_u2439.put("contextWindow", contextWindow);
        Object maxOutputTokens = effective.getMaxOutputTokens();
        if (maxOutputTokens == null) {
            maxOutputTokens = JSONObject.NULL;
        }
        $this$entryToJson_u24lambda_u2439.put("maxOutputTokens", maxOutputTokens);
        JSONObject ov = new JSONObject();
        Object displayName = entry.getOverrides().getDisplayName();
        if (displayName == null) {
            displayName = JSONObject.NULL;
        }
        ov.put("displayName", displayName);
        Object maxOutputTokens2 = entry.getOverrides().getMaxOutputTokens();
        if (maxOutputTokens2 == null) {
            maxOutputTokens2 = JSONObject.NULL;
        }
        ov.put("maxOutputTokens", maxOutputTokens2);
        Object contextWindow2 = entry.getOverrides().getContextWindow();
        if (contextWindow2 == null) {
            contextWindow2 = JSONObject.NULL;
        }
        ov.put("contextWindow", contextWindow2);
        $this$entryToJson_u24lambda_u2439.put("overrides", ov);
        Object userModifiedAt = entry.getUserModifiedAt();
        if (userModifiedAt == null) {
            userModifiedAt = JSONObject.NULL;
        }
        $this$entryToJson_u24lambda_u2439.put("userModifiedAt", userModifiedAt);
        return $this$entryToJson_u24lambda_u2439;
    }

    public final JSONObject groupsCreate(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("name", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'name' param");
        }
        String name = strOptString;
        JSONArray membersRaw = params.optJSONArray("memberEntryIds");
        List members = new ArrayList();
        if (membersRaw != null) {
            Iterable $this$map$iv = ((ProviderConfig) repo.getConfig().getValue()).getModelEntries();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ModelEntry it = (ModelEntry) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            Set knownEntryIds = CollectionsKt.toSet((List) destination$iv$iv);
            int length = membersRaw.length();
            for (int i = 0; i < length; i++) {
                String id = membersRaw.optString(i);
                Intrinsics.checkNotNull(id);
                if ((id.length() > 0) && (knownEntryIds.contains(id) || SystemVoiceEntries.INSTANCE.resolve(id) != null)) {
                    members.add(id);
                }
            }
        }
        String strOptString2 = params.optString("strategy", "fallback");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        RoutingStrategy strategy = parseStrategy(strOptString2);
        String strOptString3 = params.optString("fallbackStrategy", "default");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        FallbackStrategy fallback = parseFallback(strOptString3);
        Intrinsics.checkNotNull(name);
        ModelGroup group = new ModelGroup((String) null, name, members, strategy, fallback, (ThinkingLevel) null, contextLimitParam(params), (Integer) null, 161, (DefaultConstructorMarker) null);
        repo.addGroup(group);
        JSONObject jSONObjectPut = new JSONObject().put("group", groupToJson(repo, group));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject groupsUpdate(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("groupId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'groupId' param");
        }
        String id = strOptString;
        Intrinsics.checkNotNull(id);
        ModelGroup published = repo.group(id);
        if (published == null) {
            throw new RPCException(-32602, "Group not found: " + id);
        }
        ModelGroup current = ModelGroup.copy$default(published, (String) null, (String) null, CollectionsKt.toMutableList(published.getMemberEntryIds()), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 251, (Object) null);
        if (params.has("name")) {
            String n = params.optString("name", "");
            Intrinsics.checkNotNull(n);
            if (n.length() == 0) {
                throw new RPCException(-32602, "Group name must be non-empty");
            }
            current.setName(n);
        }
        if (params.has("memberEntryIds")) {
            JSONArray arr = params.optJSONArray("memberEntryIds");
            if (arr == null) {
                arr = new JSONArray();
            }
            Iterable $this$map$iv = ((ProviderConfig) repo.getConfig().getValue()).getModelEntries();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ModelEntry it = (ModelEntry) item$iv$iv;
                destination$iv$iv.add(it.getId());
            }
            Set knownIds = CollectionsKt.toSet((List) destination$iv$iv);
            current.getMemberEntryIds().clear();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                String mid = arr.optString(i);
                Intrinsics.checkNotNull(mid);
                if ((mid.length() > 0) && (knownIds.contains(mid) || SystemVoiceEntries.INSTANCE.resolve(mid) != null)) {
                    current.getMemberEntryIds().add(mid);
                }
            }
        }
        if (params.has("strategy")) {
            String strOptString2 = params.optString("strategy");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            current.setStrategy(parseStrategy(strOptString2));
        }
        if (params.has("fallbackStrategy")) {
            String strOptString3 = params.optString("fallbackStrategy");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            current.setFallbackStrategy(parseFallback(strOptString3));
        }
        if (params.has("contextLimitTokens")) {
            current.setContextLimitTokens(contextLimitParam(params));
        }
        repo.updateGroup(current);
        JSONObject jSONObjectPut = new JSONObject().put("group", groupToJson(repo, current));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject groupsDelete(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("groupId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'groupId' param");
        }
        String id = strOptString;
        if (!params.optBoolean("confirm", false)) {
            throw new RPCException(-32602, "Pass confirm=true to delete a group");
        }
        Intrinsics.checkNotNull(id);
        if (repo.group(id) == null) {
            throw new RPCException(-32602, "Group not found: " + id);
        }
        boolean wasDefault = Intrinsics.areEqual(((ProviderConfig) repo.getConfig().getValue()).getDefaultPrimaryGroupId(), id);
        repo.removeGroup(id);
        JSONObject $this$groupsDelete_u24lambda_u2445 = new JSONObject();
        $this$groupsDelete_u24lambda_u2445.put("groupId", id);
        $this$groupsDelete_u24lambda_u2445.put("deleted", true);
        $this$groupsDelete_u24lambda_u2445.put("wasDefault", wasDefault);
        return $this$groupsDelete_u24lambda_u2445;
    }

    public final JSONObject groupsSetDefault(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        if (!params.has("groupId")) {
            throw new RPCException(-32602, "Missing 'groupId' param");
        }
        String str = null;
        if (!params.isNull("groupId")) {
            String strOptString = params.optString("groupId", "");
            if (!(strOptString.length() == 0)) {
                str = strOptString;
            }
            str = str;
        }
        String id = str;
        if (id != null && repo.group(id) == null) {
            throw new RPCException(-32602, "Group not found: " + id);
        }
        repo.setDefaultPrimaryGroupId(id);
        JSONObject jSONObjectPut = new JSONObject().put("defaultGroupId", id == null ? JSONObject.NULL : id);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject groupsSetAgentLoop(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("groupId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'groupId' param");
        }
        final String id = strOptString;
        if (!params.has("inLoop")) {
            throw new RPCException(-32602, "Missing 'inLoop' param");
        }
        boolean want = params.optBoolean("inLoop", false);
        Intrinsics.checkNotNull(id);
        if (repo.group(id) == null) {
            throw new RPCException(-32602, "Group not found: " + id);
        }
        List current = CollectionsKt.toMutableList(((ProviderConfig) repo.getConfig().getValue()).getAgentLoopGroupIds());
        CollectionsKt.removeAll(current, new Function1() { // from class: com.openminis.app.debug.ProviderMutationMethods$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProviderMutationMethods.groupsSetAgentLoop$lambda$48(id, (String) obj));
            }
        });
        if (want) {
            current.add(id);
        }
        repo.setAgentLoopGroupIds(current);
        JSONObject $this$groupsSetAgentLoop_u24lambda_u2449 = new JSONObject();
        $this$groupsSetAgentLoop_u24lambda_u2449.put("groupId", id);
        $this$groupsSetAgentLoop_u24lambda_u2449.put("inLoop", want);
        return $this$groupsSetAgentLoop_u24lambda_u2449;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean groupsSetAgentLoop$lambda$48(String $id, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, $id);
    }

    private final RoutingStrategy parseStrategy(String s) {
        return Intrinsics.areEqual(s, "loadBalance") ? RoutingStrategy.loadBalance : RoutingStrategy.fallback;
    }

    private final FallbackStrategy parseFallback(String s) {
        return Intrinsics.areEqual(s, "always") ? FallbackStrategy.always : FallbackStrategy.default;
    }

    private final Integer contextLimitParam(JSONObject params) throws RPCException {
        if (!params.has("contextLimitTokens") || params.isNull("contextLimitTokens")) {
            return null;
        }
        int value = params.optInt("contextLimitTokens", -1);
        if (value < 0) {
            throw new RPCException(-32602, "contextLimitTokens must be a token count, or null / 0 for no cap");
        }
        Integer numValueOf = Integer.valueOf(value);
        int it = numValueOf.intValue();
        if (it > 0) {
            return numValueOf;
        }
        return null;
    }

    private final JSONObject groupToJson(ProviderRepository repo, ModelGroup group) throws JSONException {
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        JSONObject $this$groupToJson_u24lambda_u2451 = new JSONObject();
        $this$groupToJson_u24lambda_u2451.put("id", group.getId());
        $this$groupToJson_u24lambda_u2451.put("name", group.getName());
        $this$groupToJson_u24lambda_u2451.put("strategy", group.getStrategy().name());
        $this$groupToJson_u24lambda_u2451.put("fallbackStrategy", group.getFallbackStrategy().name());
        $this$groupToJson_u24lambda_u2451.put("isDefault", Intrinsics.areEqual(group.getId(), cfg.getDefaultPrimaryGroupId()));
        $this$groupToJson_u24lambda_u2451.put("inAgentLoop", cfg.getAgentLoopGroupIds().contains(group.getId()));
        Object contextLimitTokens = group.getContextLimitTokens();
        if (contextLimitTokens == null) {
            contextLimitTokens = JSONObject.NULL;
        }
        $this$groupToJson_u24lambda_u2451.put("contextLimitTokens", contextLimitTokens);
        JSONArray ids = new JSONArray();
        for (Object obj : group.getMemberEntryIds()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String m = (String) obj;
            ids.put(m);
        }
        $this$groupToJson_u24lambda_u2451.put("memberEntryIds", ids);
        return $this$groupToJson_u24lambda_u2451;
    }
}
