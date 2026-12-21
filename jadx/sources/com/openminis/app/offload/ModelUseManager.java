package com.openminis.app.offload;

import com.mibot.core.verify.Verifier;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.provider.ModelsDevApi;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelUseManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/offload/ModelUseManager;", "", "<init>", "()V", "NO_MODELS_HINT", "", "listModels", "entries", "", "Lcom/openminis/app/data/model/ModelEntry;", "instances", "", "Lcom/openminis/app/data/model/ProviderInstance;", "filter", "entryDict", "Lorg/json/JSONObject;", "entry", "instance", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelUseManager {
    public static final int $stable = 0;
    public static final ModelUseManager INSTANCE = new ModelUseManager();
    private static final String NO_MODELS_HINT = "No models available. Add a provider and its models in OmegaBot: 我的 › 模型与服务商 ([去配置](minis://settings/providers)).";

    private ModelUseManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String listModels$default(ModelUseManager modelUseManager, List list, Map map, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return modelUseManager.listModels(list, map, str);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    public final String listModels(List<ModelEntry> entries, Map<String, ProviderInstance> instances, String filter) throws JSONException {
        boolean z;
        List<ModelEntry> entries2 = entries;
        Intrinsics.checkNotNullParameter(entries2, "entries");
        Intrinsics.checkNotNullParameter(instances, "instances");
        String str = filter;
        if (!(str == null || StringsKt.isBlank(str))) {
            String q = filter.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
            List<ModelEntry> $this$filter$iv = entries2;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ModelEntry it = (ModelEntry) element$iv$iv;
                String lowerCase = it.getModel().getId().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Iterable $this$filter$iv2 = $this$filter$iv;
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) q, false, 2, (Object) null)) {
                    z = true;
                } else {
                    String lowerCase2 = it.getModel().getDisplayName().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) q, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        String lowerCase3 = it.getModel().getProvider().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        if (StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) q, false, 2, (Object) null)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
            }
            entries2 = (List) destination$iv$iv;
        }
        if (entries2.isEmpty()) {
            return filter != null ? "No models matching '" + filter + "'." : NO_MODELS_HINT;
        }
        JSONArray result = new JSONArray();
        for (ModelEntry entry : entries2) {
            result.put(entryDict(entry, instances.get(entry.getProviderInstanceId())));
        }
        String string = result.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final JSONObject entryDict(ModelEntry entry, ProviderInstance instance) throws JSONException {
        String label;
        ProviderType providerType;
        String displayName;
        Intrinsics.checkNotNullParameter(entry, "entry");
        LLMModel enrichedModel = ModelsDevApi.INSTANCE.enrichModel(entry.getModel());
        JSONArray modalities = new JSONArray();
        List<String> inputModalities = enrichedModel.getInputModalities();
        if (inputModalities == null) {
            inputModalities = CollectionsKt.emptyList();
        }
        List<String> outputModalities = enrichedModel.getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        List<String> listListOf = (inputModalities.isEmpty() && outputModalities.isEmpty()) ? CollectionsKt.listOf("text") : inputModalities;
        List<String> listListOf2 = (inputModalities.isEmpty() && outputModalities.isEmpty()) ? CollectionsKt.listOf("text") : outputModalities;
        if (listListOf.contains("text")) {
            modalities.put(VoiceCorrectionDb.SOURCE_TEXT);
        }
        if (listListOf2.contains("text")) {
            modalities.put("text_output");
        }
        if (listListOf.contains(Verifier.IMAGE)) {
            modalities.put("image_input");
        }
        if (listListOf2.contains(Verifier.IMAGE)) {
            modalities.put("image_output");
        }
        if (listListOf.contains("audio")) {
            modalities.put("audio_input");
        }
        if (listListOf2.contains("audio")) {
            modalities.put("audio_output");
        }
        if (listListOf.contains("video")) {
            modalities.put("video_input");
        }
        if (listListOf2.contains("video")) {
            modalities.put("video_output");
        }
        if (listListOf.contains("pdf")) {
            modalities.put("pdf_input");
        }
        JSONObject $this$entryDict_u24lambda_u242 = new JSONObject();
        $this$entryDict_u24lambda_u242.put("entry_id", entry.getId());
        $this$entryDict_u24lambda_u242.put("model_id", entry.getModel().getId());
        $this$entryDict_u24lambda_u242.put("display_name", entry.getModel().getDisplayName());
        $this$entryDict_u24lambda_u242.put("provider", entry.getModel().getProvider());
        String str = "unknown";
        if (instance == null || (label = instance.getLabel()) == null) {
            label = "unknown";
        }
        $this$entryDict_u24lambda_u242.put("instance_label", label);
        if (instance != null && (providerType = instance.getProviderType()) != null && (displayName = providerType.getDisplayName()) != null) {
            str = displayName;
        }
        $this$entryDict_u24lambda_u242.put("provider_type", str);
        $this$entryDict_u24lambda_u242.put("modalities", modalities);
        Integer contextWindow = entry.getModel().getContextWindow();
        if (contextWindow == null) {
            contextWindow = enrichedModel.getContextWindow();
        }
        if (contextWindow != null) {
            int it = contextWindow.intValue();
            $this$entryDict_u24lambda_u242.put("context_window", it);
        }
        return $this$entryDict_u24lambda_u242;
    }
}
