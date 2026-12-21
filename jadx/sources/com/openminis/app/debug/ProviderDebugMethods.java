package com.openminis.app.debug;

import android.content.Context;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.SystemVoiceEntries;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProviderDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u0016\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tJ\u001e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/debug/ProviderDebugMethods;", "", "<init>", "()V", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "context", "Landroid/content/Context;", "types", "Lorg/json/JSONObject;", "typeSpec", "type", "Lcom/openminis/app/data/model/ProviderType;", "defaultBaseURL", "", "instancesList", "params", "modelsList", "export", "import", "groupsList", "quickTest", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderDebugMethods {
    public static final int $stable = 0;
    public static final ProviderDebugMethods INSTANCE = new ProviderDebugMethods();

    /* JADX INFO: compiled from: ProviderDebugMethods.kt */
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
                iArr[ProviderType.openAI.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ProviderType.gemini.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ProviderType.openRouter.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ProviderType.xAI.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ProviderType.kimiCode.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ProviderType.githubCopilot.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[ProviderType.openAIResponses.ordinal()] = 8;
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

    /* JADX INFO: renamed from: com.openminis.app.debug.ProviderDebugMethods$quickTest$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderDebugMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ProviderDebugMethods", f = "ProviderDebugMethods.kt", i = {0, 0, 0, 0, 0, 0}, l = {327}, m = "quickTest", n = {"context", "repo", "entry", "results", "kind", "t0"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProviderDebugMethods.this.quickTest(null, null, (Continuation) this);
        }
    }

    private ProviderDebugMethods() {
    }

    private final ProviderRepository repo(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
        if (app == null) {
            throw new RPCException(-32000, "MinisApp not initialized");
        }
        app.getProviderRepository().ensureConfigLoaded$app_githubDebug();
        return app.getProviderRepository();
    }

    public final JSONObject types() throws JSONException {
        JSONArray arr = new JSONArray();
        for (ProviderType type : ProviderType.values()) {
            arr.put(typeSpec(type));
        }
        JSONObject jSONObjectPut = new JSONObject().put("types", arr);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONObject typeSpec(ProviderType type) throws JSONException {
        Object obj;
        JSONArray supportedCreds = new JSONArray();
        supportedCreds.put("apiKey");
        if (type == ProviderType.anthropic || type == ProviderType.openAI) {
            supportedCreds.put("oauth");
        }
        JSONArray builtInIds = new JSONArray();
        for (LLMModel m : type.getBuiltInModels()) {
            builtInIds.put(m.getId());
        }
        boolean customBaseSupported = type == ProviderType.openAI || type == ProviderType.anthropic;
        JSONObject $this$typeSpec_u24lambda_u241 = new JSONObject();
        $this$typeSpec_u24lambda_u241.put("id", type.name());
        $this$typeSpec_u24lambda_u241.put("displayName", type.getDisplayName());
        $this$typeSpec_u24lambda_u241.put("supportedCredentials", supportedCreds);
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                obj = "claude";
                break;
            case 2:
                obj = "codex";
                break;
            default:
                obj = JSONObject.NULL;
                break;
        }
        $this$typeSpec_u24lambda_u241.put("oauthFlow", obj);
        $this$typeSpec_u24lambda_u241.put("defaultBaseURL", INSTANCE.defaultBaseURL(type));
        $this$typeSpec_u24lambda_u241.put("customBaseURLSupported", customBaseSupported);
        $this$typeSpec_u24lambda_u241.put("appendV1SuffixConfigurable", customBaseSupported);
        $this$typeSpec_u24lambda_u241.put("builtInModelIds", builtInIds);
        return $this$typeSpec_u24lambda_u241;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String defaultBaseURL(ProviderType type) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return "https://api.anthropic.com";
            case 2:
            case 8:
                return "https://api.openai.com";
            case 3:
                return "https://generativelanguage.googleapis.com";
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                return "https://openrouter.ai/api/v1";
            case 5:
                return "https://api.x.ai/v1";
            case 6:
                return "https://api.kimi.com/coding/v1";
            case 7:
                return "https://api.githubcopilot.com";
            case 9:
            case 10:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final JSONObject instancesList(Context context, JSONObject params) throws JSONException, RPCException {
        Object objName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        boolean z = true;
        boolean includeDisabled = params.optBoolean("includeDisabled", true);
        ProviderConfig cfg = (ProviderConfig) repo.getConfig().getValue();
        JSONArray arr = new JSONArray();
        for (ProviderInstance inst : cfg.getInstances()) {
            if (includeDisabled || inst.isEnabled()) {
                int count$iv = 0;
                boolean hasKey = repo.usableApiKey(inst) != null ? z : false;
                Iterable $this$count$iv = cfg.getModelEntries();
                if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                    count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        ModelEntry it = (ModelEntry) element$iv;
                        if (Intrinsics.areEqual(it.getProviderInstanceId(), inst.getId())) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                int entryCount = count$iv;
                JSONObject $this$instancesList_u24lambda_u243 = new JSONObject();
                $this$instancesList_u24lambda_u243.put("id", inst.getId());
                $this$instancesList_u24lambda_u243.put("label", inst.getLabel());
                $this$instancesList_u24lambda_u243.put("providerType", inst.getProviderType().name());
                $this$instancesList_u24lambda_u243.put("credentialType", inst.getCredentialType().name());
                $this$instancesList_u24lambda_u243.put("isEnabled", inst.isEnabled());
                Object customBaseURL = inst.getCustomBaseURL();
                if (customBaseURL == null) {
                    customBaseURL = JSONObject.NULL;
                }
                $this$instancesList_u24lambda_u243.put("customBaseURL", customBaseURL);
                $this$instancesList_u24lambda_u243.put("appendV1Suffix", inst.getAppendV1Suffix());
                $this$instancesList_u24lambda_u243.put("useResponsesAPI", inst.getUseResponsesAPI());
                $this$instancesList_u24lambda_u243.put("imageEndpointMode", inst.getImageEndpointMode().name());
                ImageEndpointMode imageEndpointResolved = inst.getImageEndpointResolved();
                if (imageEndpointResolved == null || (objName = imageEndpointResolved.name()) == null) {
                    objName = JSONObject.NULL;
                }
                $this$instancesList_u24lambda_u243.put("imageEndpointResolved", objName);
                Object customUserAgent = inst.getCustomUserAgent();
                if (customUserAgent == null) {
                    customUserAgent = JSONObject.NULL;
                }
                $this$instancesList_u24lambda_u243.put("customUserAgent", customUserAgent);
                $this$instancesList_u24lambda_u243.put("createdAt", inst.getCreatedAt());
                $this$instancesList_u24lambda_u243.put("hasCredential", hasKey);
                $this$instancesList_u24lambda_u243.put("modelEntryCount", entryCount);
                arr.put($this$instancesList_u24lambda_u243);
                z = true;
            }
        }
        JSONObject $this$instancesList_u24lambda_u244 = new JSONObject();
        $this$instancesList_u24lambda_u244.put("count", arr.length());
        $this$instancesList_u24lambda_u244.put("instances", arr);
        return $this$instancesList_u24lambda_u244;
    }

    public final JSONObject modelsList(Context context, JSONObject params) throws JSONException, RPCException {
        List list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo = repo(context);
        String strOptString = params.optString("instanceId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'instanceId' param");
        }
        String instanceId = strOptString;
        boolean includeHidden = params.optBoolean("includeHidden", false);
        Intrinsics.checkNotNull(instanceId);
        ProviderInstance instance = repo.instance(instanceId);
        if (instance == null) {
            throw new RPCException(-32602, "Instance not found: " + instanceId);
        }
        Iterable $this$filter$iv = ((ProviderConfig) repo.getConfig().getValue()).getModelEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelEntry it = (ModelEntry) element$iv$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List all = (List) destination$iv$iv;
        if (includeHidden) {
            list = all;
        } else {
            List $this$filter$iv2 = all;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                ModelEntry it2 = (ModelEntry) element$iv$iv2;
                if (!it2.isHidden()) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            list = (List) destination$iv$iv2;
        }
        List<ModelEntry> visible = list;
        JSONArray jSONArray = new JSONArray();
        for (ModelEntry entry : visible) {
            LLMModel effective = entry.getModel();
            JSONObject $this$modelsList_u24lambda_u248 = new JSONObject();
            List all2 = all;
            $this$modelsList_u24lambda_u248.put("id", entry.getId());
            $this$modelsList_u24lambda_u248.put("modelId", effective.getId());
            $this$modelsList_u24lambda_u248.put("displayName", effective.getDisplayName());
            ProviderRepository repo2 = repo;
            $this$modelsList_u24lambda_u248.put("baseModelDisplayName", entry.getBaseModel().getDisplayName());
            $this$modelsList_u24lambda_u248.put("isCustom", entry.isCustom());
            $this$modelsList_u24lambda_u248.put("isHidden", entry.isHidden());
            Object supportsReasoning = effective.getSupportsReasoning();
            if (supportsReasoning == null) {
                supportsReasoning = JSONObject.NULL;
            }
            $this$modelsList_u24lambda_u248.put("supportsReasoning", supportsReasoning);
            Object contextWindow = effective.getContextWindow();
            if (contextWindow == null) {
                contextWindow = JSONObject.NULL;
            }
            $this$modelsList_u24lambda_u248.put("contextWindow", contextWindow);
            Object maxOutputTokens = effective.getMaxOutputTokens();
            if (maxOutputTokens == null) {
                maxOutputTokens = JSONObject.NULL;
            }
            $this$modelsList_u24lambda_u248.put("maxOutputTokens", maxOutputTokens);
            JSONObject ov = new JSONObject();
            Object displayName = entry.getOverrides().getDisplayName();
            if (displayName == null) {
                displayName = JSONObject.NULL;
            }
            boolean includeHidden2 = includeHidden;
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
            $this$modelsList_u24lambda_u248.put("overrides", ov);
            Object userModifiedAt = entry.getUserModifiedAt();
            if (userModifiedAt == null) {
                userModifiedAt = JSONObject.NULL;
            }
            $this$modelsList_u24lambda_u248.put("userModifiedAt", userModifiedAt);
            jSONArray.put($this$modelsList_u24lambda_u248);
            all = all2;
            repo = repo2;
            includeHidden = includeHidden2;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("instanceId", instanceId);
        jSONObject.put("instanceLabel", instance.getLabel());
        jSONObject.put("count", jSONArray.length());
        jSONObject.put("entries", jSONArray);
        return jSONObject;
    }

    public final JSONObject export(Context context, JSONObject params) throws JSONException, RPCException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("instanceId", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'instanceId' param");
        }
        String instanceId = strOptString;
        ProviderRepository repo = repo(context);
        Intrinsics.checkNotNull(instanceId);
        ProviderInstance instance = repo.instance(instanceId);
        if (instance == null) {
            throw new RPCException(-32602, "Instance not found: " + instanceId);
        }
        String raw = repo.exportInstanceJSON(instanceId);
        if (raw == null) {
            throw new RPCException(-32000, "Export failed for instance " + instanceId);
        }
        JSONObject payload = new JSONObject(raw);
        JSONObject $this$export_u24lambda_u2411 = new JSONObject();
        $this$export_u24lambda_u2411.put("version", 1);
        $this$export_u24lambda_u2411.put("exportedAt", System.currentTimeMillis());
        $this$export_u24lambda_u2411.put("platform", "android");
        $this$export_u24lambda_u2411.put("instanceId", instanceId);
        $this$export_u24lambda_u2411.put("instanceLabel", instance.getLabel());
        $this$export_u24lambda_u2411.put("config", payload);
        return $this$export_u24lambda_u2411;
    }

    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final JSONObject m12import(Context context, JSONObject params) throws JSONException, RPCException {
        String configJson;
        Object element$iv;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        String strOptString = params.optString("configJson", "");
        if (strOptString.length() == 0) {
            throw new RPCException(-32602, "Missing 'configJson' param");
        }
        String raw = strOptString;
        try {
            JSONObject parsed = new JSONObject(raw);
            if (parsed.has("config") && parsed.optJSONObject("config") != null) {
                JSONObject jSONObjectOptJSONObject = parsed.optJSONObject("config");
                Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                configJson = jSONObjectOptJSONObject.toString();
            } else {
                configJson = raw;
            }
            ProviderRepository repo = repo(context);
            Intrinsics.checkNotNull(configJson);
            String resolvedLabel = repo.importInstanceJSON(configJson);
            if (resolvedLabel == null) {
                throw new RPCException(-32000, "Import failed — invalid or unsupported configJson");
            }
            List $this$lastOrNull$iv = ((ProviderConfig) repo.getConfig().getValue()).getInstances();
            ListIterator iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
            do {
                if (iterator$iv.hasPrevious()) {
                    element$iv = iterator$iv.previous();
                    it = (ProviderInstance) element$iv;
                } else {
                    element$iv = null;
                    break;
                }
            } while (!Intrinsics.areEqual(it.getLabel(), resolvedLabel));
            ProviderInstance newInstance = (ProviderInstance) element$iv;
            if (newInstance == null) {
                throw new RPCException(-32000, "Import succeeded but instance lookup failed");
            }
            JSONObject $this$import_u24lambda_u2414 = new JSONObject();
            $this$import_u24lambda_u2414.put("instanceId", newInstance.getId());
            $this$import_u24lambda_u2414.put("instanceLabel", newInstance.getLabel());
            $this$import_u24lambda_u2414.put("modelEntryCount", repo.entriesFor(newInstance.getId()).size());
            $this$import_u24lambda_u2414.put("success", true);
            return $this$import_u24lambda_u2414;
        } catch (Exception e) {
            throw new RPCException(-32602, "Invalid configJson: " + e.getMessage());
        }
    }

    public final JSONObject groupsList(Context context, JSONObject params) throws JSONException, RPCException {
        ProviderRepository repo;
        boolean includeMembers;
        Iterator it;
        Object next;
        ProviderRepository repo2;
        Object next2;
        ModelEntry it2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ProviderRepository repo3 = repo(context);
        boolean includeMembers2 = params.optBoolean("includeMembers", true);
        ProviderConfig cfg = (ProviderConfig) repo3.getConfig().getValue();
        JSONArray jSONArray = new JSONArray();
        Iterator it3 = cfg.getModelGroups().iterator();
        while (it3.hasNext()) {
            ModelGroup group = (ModelGroup) it3.next();
            boolean isDefault = Intrinsics.areEqual(group.getId(), cfg.getDefaultPrimaryGroupId());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", group.getId());
            jSONObject.put("name", group.getName());
            jSONObject.put("strategy", group.getStrategy().name());
            jSONObject.put("fallbackStrategy", group.getFallbackStrategy().name());
            jSONObject.put("isDefault", isDefault);
            jSONObject.put("inAgentLoop", cfg.getAgentLoopGroupIds().contains(group.getId()));
            JSONArray ids = new JSONArray();
            for (Object obj : group.getMemberEntryIds()) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                String id = (String) obj;
                ids.put(id);
            }
            jSONObject.put("memberEntryIds", ids);
            if (includeMembers2) {
                JSONArray members = new JSONArray();
                for (Object obj2 : group.getMemberEntryIds()) {
                    Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                    String memberId = (String) obj2;
                    Iterator it4 = cfg.getModelEntries().iterator();
                    do {
                        if (!it4.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it4.next();
                        it2 = (ModelEntry) next;
                    } while (!Intrinsics.areEqual(it2.getId(), memberId));
                    ModelEntry modelEntryResolve = (ModelEntry) next;
                    if (modelEntryResolve != null || (modelEntryResolve = SystemVoiceEntries.INSTANCE.resolve(memberId)) != null) {
                        ModelEntry entry = modelEntryResolve;
                        Iterator it5 = cfg.getInstances().iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                repo2 = repo3;
                                next2 = null;
                                break;
                            }
                            next2 = it5.next();
                            ProviderInstance it6 = (ProviderInstance) next2;
                            repo2 = repo3;
                            if (Intrinsics.areEqual(it6.getId(), entry.getProviderInstanceId())) {
                                break;
                            }
                            repo3 = repo2;
                        }
                        ProviderInstance providerInstance = (ProviderInstance) next2;
                        String instLabel = providerInstance != null ? providerInstance.getLabel() : null;
                        JSONObject $this$groupsList_u24lambda_u2418 = new JSONObject();
                        boolean includeMembers3 = includeMembers2;
                        Iterator it7 = it3;
                        $this$groupsList_u24lambda_u2418.put("entryId", entry.getId());
                        $this$groupsList_u24lambda_u2418.put("modelId", entry.getBaseModel().getId());
                        $this$groupsList_u24lambda_u2418.put("displayName", entry.getModel().getDisplayName());
                        $this$groupsList_u24lambda_u2418.put("providerLabel", instLabel == null ? "" : instLabel);
                        members.put($this$groupsList_u24lambda_u2418);
                        includeMembers2 = includeMembers3;
                        it3 = it7;
                        repo3 = repo2;
                    }
                }
                repo = repo3;
                includeMembers = includeMembers2;
                it = it3;
                jSONObject.put("members", members);
            } else {
                repo = repo3;
                includeMembers = includeMembers2;
                it = it3;
            }
            jSONArray.put(jSONObject);
            includeMembers2 = includeMembers;
            it3 = it;
            repo3 = repo;
        }
        JSONObject jSONObject2 = new JSONObject();
        Object defaultPrimaryGroupId = cfg.getDefaultPrimaryGroupId();
        if (defaultPrimaryGroupId == null) {
            defaultPrimaryGroupId = JSONObject.NULL;
        }
        jSONObject2.put("defaultGroupId", defaultPrimaryGroupId);
        jSONObject2.put("count", jSONArray.length());
        jSONObject2.put("groups", jSONArray);
        return jSONObject2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x0267  */
    /* JADX WARN: Code duplicated, block: B:109:0x0280  */
    /* JADX WARN: Code duplicated, block: B:111:0x028c  */
    /* JADX WARN: Code duplicated, block: B:112:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:118:0x030c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x018e  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ef  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x01ef -> B:140:0x01f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object quickTest(android.content.Context r22, org.json.JSONObject r23, kotlin.coroutines.Continuation<? super org.json.JSONObject> r24) {
        /*
            Method dump skipped, instruction units count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.debug.ProviderDebugMethods.quickTest(android.content.Context, org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
