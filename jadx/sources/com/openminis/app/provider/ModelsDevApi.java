package com.openminis.app.provider;

import android.content.Context;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.diagnostics.ThreadNames;
import com.openminis.app.network.NetworkHttp;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ModelsDevApi.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002deB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000b2\u0006\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020%J\u000e\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"J\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0\u000bJ\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010-\u001a\u00020\u0005H\u0000¢\u0006\u0002\b.J3\u0010/\u001a\u0004\u0018\u00010\u00122\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\n2\u0006\u00101\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0000¢\u0006\u0002\b2J\u0015\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0002\b5J-\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\nH\u0000¢\u0006\u0002\b7J(\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\nH\u0002J+\u0010:\u001a\u0004\u0018\u00010\u00122\u0006\u0010;\u001a\u00020\u00052\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\nH\u0000¢\u0006\u0002\b=J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010;\u001a\u00020\u0005H\u0000¢\u0006\u0002\b?J\u0015\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020\u0005H\u0000¢\u0006\u0002\bBJ(\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\nH\u0002J-\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\n2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\nH\u0000¢\u0006\u0002\bEJ#\u0010F\u001a\u00020\u00122\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u00104\u001a\u00020\u0005H\u0000¢\u0006\u0002\bHJ\u001d\u0010I\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u0012H\u0000¢\u0006\u0002\bKJ\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\"0\u000b2\u0006\u00101\u001a\u00020\rH\u0002J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010N\u001a\u00020\u0005H\u0002J\u0010\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0005H\u0002J\u0012\u0010Q\u001a\u0004\u0018\u00010\u00052\u0006\u0010R\u001a\u00020\u0005H\u0002J\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\nJ\u0016\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002J\b\u0010U\u001a\u00020\u001fH\u0002J\b\u0010V\u001a\u00020\u001fH\u0002J#\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\u0006\u0010X\u001a\u00020\u0005H\u0000¢\u0006\u0002\bYJ\u001a\u0010Z\u001a\u0004\u0018\u00010\r2\u0006\u00104\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\\H\u0002J\u0018\u0010]\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\\H\u0002J\u0016\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002J\n\u0010_\u001a\u0004\u0018\u00010`H\u0002J\"\u0010a\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\n\u0012\u0004\u0012\u00020\b\u0018\u00010bH\u0002J\u0010\u0010c\u001a\u00020\u001f2\u0006\u0010X\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0012\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/openminis/app/provider/ModelsDevApi;", "", "<init>", "()V", "TAG", "", "SOURCE_URL", "CACHE_TTL_MS", "", "providerKeyMap", "", "", "cachedRegistry", "Lcom/openminis/app/provider/ModelsDevApi$ProviderEntry;", "cacheTimestamp", "fetchedAt", "MANUAL_REFRESH_FRESH_MS", "cachedAggregateIndex", "Lcom/openminis/app/provider/ModelsDevApi$ModelDevEntry;", "aggregateIndexBuiltFrom", "aggregateIndexRegistry", "cachedStage2Index", "stage2IndexBuiltFrom", "stage2IndexRegistry", "isRefreshing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "appContext", "Landroid/content/Context;", "client", "Lokhttp3/OkHttpClient;", "init", "", "context", "fetchModels", "Lcom/openminis/app/data/model/LLMModel;", "forBaseURL", "fresh", "", "enrichModel", "model", "enrichModels", "models", "MIN_ALIAS_SEGMENTS", "", "aliasCandidates", "modelId", "aliasCandidates$app_githubDebug", "resolveDevEntry", "registry", "provider", "resolveDevEntry$app_githubDebug", "normalizedModelKey", "id", "normalizedModelKey$app_githubDebug", "buildStage2Index", "buildStage2Index$app_githubDebug", "stage2Index", "MIN_PREFIX_SEGMENTS", "prefixMatch", "wanted", "index", "prefixMatch$app_githubDebug", "normalizedPrefixes", "normalizedPrefixes$app_githubDebug", "isUnrecognizedProvider", "providerName", "isUnrecognizedProvider$app_githubDebug", "aggregateIndex", "buildAggregateIndex", "buildAggregateIndex$app_githubDebug", "aggregate", "records", "aggregate$app_githubDebug", "applyDevData", "devModel", "applyDevData$app_githubDebug", "buildModels", "normalizedCandidates", ImagesContract.URL, "stripTrailingSlash", "s", "extractHost", "urlString", "registrySnapshot", "loadRegistry", "scheduleBackgroundRefresh", "refreshFromNetwork", "parseRegistry", "jsonStr", "parseRegistry$app_githubDebug", "parseProviderEntry", "obj", "Lorg/json/JSONObject;", "parseModelDevEntry", "loadBundledRegistry", "getCacheFile", "Ljava/io/File;", "loadDiskCache", "Lkotlin/Pair;", "saveDiskCache", "ProviderEntry", "ModelDevEntry", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelsDevApi {
    private static final long CACHE_TTL_MS = 172800000;
    private static final long MANUAL_REFRESH_FRESH_MS = 600000;
    private static final int MIN_ALIAS_SEGMENTS = 2;
    private static final int MIN_PREFIX_SEGMENTS = 2;
    private static final String SOURCE_URL = "https://models.dev/api.json";
    private static final String TAG = "ModelsDevApi";
    private static Map<String, ProviderEntry> aggregateIndexRegistry;
    private static Context appContext;
    private static long cacheTimestamp;
    private static Map<String, ModelDevEntry> cachedAggregateIndex;
    private static Map<String, ProviderEntry> cachedRegistry;
    private static Map<String, ModelDevEntry> cachedStage2Index;
    private static volatile long fetchedAt;
    private static Map<String, ProviderEntry> stage2IndexRegistry;
    public static final ModelsDevApi INSTANCE = new ModelsDevApi();
    private static final Map<String, List<String>> providerKeyMap = MapsKt.mapOf(TuplesKt.to("Anthropic", CollectionsKt.listOf("anthropic")), TuplesKt.to("Google", CollectionsKt.listOf((Object[]) new String[]{"google", "google-vertex"})), TuplesKt.to("OpenAI", CollectionsKt.listOf("openai")), TuplesKt.to("OpenRouter", CollectionsKt.listOf("openrouter")), TuplesKt.to("Antigravity", CollectionsKt.emptyList()));
    private static long aggregateIndexBuiltFrom = -1;
    private static long stage2IndexBuiltFrom = -1;
    private static final AtomicBoolean isRefreshing = new AtomicBoolean(false);
    private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();
    public static final int $stable = 8;

    private ModelsDevApi() {
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
    }

    public static /* synthetic */ List fetchModels$default(ModelsDevApi modelsDevApi, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return modelsDevApi.fetchModels(str, z);
    }

    public final List<LLMModel> fetchModels(String forBaseURL, boolean fresh) {
        String providerHost;
        Intrinsics.checkNotNullParameter(forBaseURL, "forBaseURL");
        if (fresh && System.currentTimeMillis() - fetchedAt > 600000) {
            refreshFromNetwork();
        }
        Map<String, ProviderEntry> mapLoadRegistry = loadRegistry();
        if (mapLoadRegistry == null) {
            return CollectionsKt.emptyList();
        }
        List<String> listNormalizedCandidates = normalizedCandidates(forBaseURL);
        Iterator<Map.Entry<String, ProviderEntry>> it = mapLoadRegistry.entrySet().iterator();
        while (it.hasNext()) {
            ProviderEntry provider = it.next().getValue();
            String api = provider.getApi();
            if (api != null) {
                if (api.length() == 0) {
                    continue;
                } else {
                    String normalizedAPI = stripTrailingSlash(api);
                    for (String candidate : listNormalizedCandidates) {
                        if (Intrinsics.areEqual(candidate, normalizedAPI)) {
                            List<LLMModel> listBuildModels = buildModels(provider);
                            Log.d(TAG, "Exact match " + provider.getId() + " (api=" + api + ") — " + listBuildModels.size() + " models");
                            return listBuildModels;
                        }
                    }
                }
            }
        }
        String inputHost = extractHost(forBaseURL);
        if (inputHost != null) {
            Iterator<Map.Entry<String, ProviderEntry>> it2 = mapLoadRegistry.entrySet().iterator();
            while (it2.hasNext()) {
                ProviderEntry provider2 = it2.next().getValue();
                String api2 = provider2.getApi();
                if (api2 != null && (providerHost = extractHost(api2)) != null && Intrinsics.areEqual(inputHost, providerHost)) {
                    List<LLMModel> listBuildModels2 = buildModels(provider2);
                    Log.d(TAG, "Host match " + provider2.getId() + " (host=" + providerHost + ") — " + listBuildModels2.size() + " models");
                    return listBuildModels2;
                }
            }
        }
        Log.d(TAG, "No models.dev match for base URL: " + forBaseURL);
        return CollectionsKt.emptyList();
    }

    public final LLMModel enrichModel(LLMModel model) {
        ModelDevEntry devModel;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<String, ProviderEntry> mapLoadRegistry = loadRegistry();
        return (mapLoadRegistry == null || (devModel = resolveDevEntry$app_githubDebug(mapLoadRegistry, model.getProvider(), model.getId())) == null) ? model : applyDevData$app_githubDebug(model, devModel);
    }

    public final List<LLMModel> enrichModels(List<LLMModel> models) {
        LLMModel lLMModelApplyDevData$app_githubDebug;
        Intrinsics.checkNotNullParameter(models, "models");
        Map<String, ProviderEntry> mapLoadRegistry = loadRegistry();
        if (mapLoadRegistry == null) {
            return models;
        }
        List<LLMModel> $this$map$iv = models;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            LLMModel model = (LLMModel) item$iv$iv;
            ModelDevEntry it = INSTANCE.resolveDevEntry$app_githubDebug(mapLoadRegistry, model.getProvider(), model.getId());
            if (it != null && (lLMModelApplyDevData$app_githubDebug = INSTANCE.applyDevData$app_githubDebug(model, it)) != null) {
                model = lLMModelApplyDevData$app_githubDebug;
            }
            destination$iv$iv.add(model);
        }
        return (List) destination$iv$iv;
    }

    public final List<String> aliasCandidates$app_githubDebug(String modelId) {
        int count$iv;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        List<String> listMutableListOf = CollectionsKt.mutableListOf(modelId);
        String current = modelId;
        while (true) {
            int cut = StringsKt.lastIndexOfAny$default((CharSequence) current, new char[]{Soundex.SILENT_MARKER, AbstractJsonLexerKt.COLON}, 0, false, 6, (Object) null);
            if (cut <= 0) {
                break;
            }
            String strSubstring = current.substring(0, cut);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            current = strSubstring;
            Iterable $this$count$iv = StringsKt.split$default((CharSequence) current, new char[]{Soundex.SILENT_MARKER, AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    String it = (String) element$iv;
                    if ((it.length() > 0) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int segments = count$iv;
            if (segments < 2) {
                break;
            }
            if (!Intrinsics.areEqual(current, modelId)) {
                listMutableListOf.add(current);
            }
        }
        return listMutableListOf;
    }

    public final ModelDevEntry resolveDevEntry$app_githubDebug(Map<String, ProviderEntry> registry, String provider, String modelId) {
        Object obj;
        Map<String, ModelDevEntry> models;
        Map<String, ModelDevEntry> models2;
        ModelDevEntry it;
        ModelDevEntry it2;
        Map<String, ProviderEntry> registry2 = registry;
        Intrinsics.checkNotNullParameter(registry2, "registry");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        List<String> listEmptyList = providerKeyMap.get(provider);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        String wanted = normalizedModelKey$app_githubDebug(modelId);
        for (String key : listEmptyList) {
            ProviderEntry prov = registry2.get(key);
            if (prov != null) {
                ModelDevEntry it3 = prov.getModels().get(modelId);
                if (it3 != null) {
                    return it3;
                }
                for (String id : CollectionsKt.sorted(prov.getModels().keySet())) {
                    if (Intrinsics.areEqual(normalizedModelKey$app_githubDebug(id), wanted) && (it2 = prov.getModels().get(id)) != null) {
                        return it2;
                    }
                }
            }
        }
        Map<String, ModelDevEntry> mapStage2Index = stage2Index(registry);
        ModelDevEntry it4 = mapStage2Index.get(wanted);
        if (it4 != null) {
            return it4;
        }
        ModelDevEntry it5 = prefixMatch$app_githubDebug(wanted, mapStage2Index);
        if (it5 != null) {
            return it5;
        }
        for (String candidate : aliasCandidates$app_githubDebug(modelId)) {
            for (String key2 : listEmptyList) {
                ProviderEntry providerEntry = registry2.get(key2);
                if (providerEntry != null && (models2 = providerEntry.getModels()) != null && (it = models2.get(candidate)) != null) {
                    return it;
                }
            }
            Iterable $this$mapNotNull$iv = CollectionsKt.sorted(registry.keySet());
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                ProviderEntry providerEntry2 = registry2.get((String) element$iv$iv$iv);
                ModelDevEntry modelDevEntry = (providerEntry2 == null || (models = providerEntry2.getModels()) == null) ? null : models.get(candidate);
                if (modelDevEntry != null) {
                    destination$iv$iv.add(modelDevEntry);
                }
                registry2 = registry;
            }
            List candidates = (List) destination$iv$iv;
            List $this$firstOrNull$iv = candidates;
            Iterator it6 = $this$firstOrNull$iv.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj = null;
                    break;
                }
                Object element$iv = it6.next();
                List<String> reasoningEffortValues = ((ModelDevEntry) element$iv).getReasoningEffortValues();
                if (!(reasoningEffortValues == null || reasoningEffortValues.isEmpty())) {
                    obj = element$iv;
                    break;
                }
            }
            ModelDevEntry best = (ModelDevEntry) obj;
            if (best == null) {
                best = (ModelDevEntry) CollectionsKt.firstOrNull(candidates);
            }
            if (best != null) {
                return best;
            }
            registry2 = registry;
        }
        if (!isUnrecognizedProvider$app_githubDebug(provider)) {
            return null;
        }
        Map<String, ModelDevEntry> mapAggregateIndex = aggregateIndex(registry);
        for (String candidate2 : CollectionsKt.plus((Collection) normalizedPrefixes$app_githubDebug(wanted), (Iterable) aliasCandidates$app_githubDebug(modelId))) {
            ModelDevEntry it7 = mapAggregateIndex.get(candidate2);
            if (it7 != null) {
                Log.i(TAG, "aggregate fallback: " + modelId + " -> prefix " + candidate2);
                return it7;
            }
        }
        return null;
    }

    public final String normalizedModelKey$app_githubDebug(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String lowerCase = StringsKt.substringAfterLast$default(id, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.replace$default(StringsKt.replace$default(lowerCase, '.', Soundex.SILENT_MARKER, false, 4, (Object) null), '_', Soundex.SILENT_MARKER, false, 4, (Object) null);
    }

    public final Map<String, ModelDevEntry> buildStage2Index$app_githubDebug(Map<String, ProviderEntry> registry) {
        Map $this$mapValues$iv;
        int $i$f$mapValues;
        Object element$iv;
        ModelDevEntry modelDevEntry;
        Object answer$iv;
        Intrinsics.checkNotNullParameter(registry, "registry");
        Map element$iv$iv = new LinkedHashMap();
        for (String provKey : CollectionsKt.sorted(registry.keySet())) {
            ProviderEntry prov = registry.get(provKey);
            if (prov != null) {
                for (String id : CollectionsKt.sorted(prov.getModels().keySet())) {
                    ModelDevEntry entry = prov.getModels().get(id);
                    if (entry != null) {
                        Map $this$getOrPut$iv = element$iv$iv;
                        String strNormalizedModelKey$app_githubDebug = normalizedModelKey$app_githubDebug(id);
                        Object value$iv = $this$getOrPut$iv.get(strNormalizedModelKey$app_githubDebug);
                        if (value$iv == null) {
                            answer$iv = new ArrayList();
                            $this$getOrPut$iv.put(strNormalizedModelKey$app_githubDebug, answer$iv);
                        } else {
                            answer$iv = value$iv;
                        }
                        ((List) answer$iv).add(entry);
                    }
                }
            }
        }
        Map $this$mapValues$iv2 = element$iv$iv;
        int $i$f$mapValues2 = 0;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv2.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValues$iv2.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            List candidates = (List) ((Map.Entry) element$iv$iv$iv).getValue();
            List $this$filter$iv = candidates;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map grouped = element$iv$iv;
                Object element$iv$iv2 = it.next();
                ModelDevEntry it2 = (ModelDevEntry) element$iv$iv2;
                if (it2.getReasoningEffortValues() != null) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                element$iv$iv = grouped;
            }
            Map grouped2 = element$iv$iv;
            List<ModelDevEntry> declaring = (List) destination$iv$iv2;
            if (declaring.isEmpty()) {
                modelDevEntry = (ModelDevEntry) CollectionsKt.first(candidates);
                $this$mapValues$iv = $this$mapValues$iv2;
                $i$f$mapValues = $i$f$mapValues2;
            } else {
                final List $this$groupingBy$iv = declaring;
                $this$mapValues$iv = $this$mapValues$iv2;
                Map counts = GroupingKt.eachCount(new Grouping<ModelDevEntry, List<? extends String>>() { // from class: com.openminis.app.provider.ModelsDevApi$buildStage2Index$lambda$15$$inlined$groupingBy$1
                    @Override // kotlin.collections.Grouping
                    public Iterator<ModelsDevApi.ModelDevEntry> sourceIterator() {
                        return $this$groupingBy$iv.iterator();
                    }

                    @Override // kotlin.collections.Grouping
                    public List<? extends String> keyOf(ModelsDevApi.ModelDevEntry element) {
                        ModelsDevApi.ModelDevEntry it3 = element;
                        List<String> reasoningEffortValues = it3.getReasoningEffortValues();
                        Intrinsics.checkNotNull(reasoningEffortValues);
                        return reasoningEffortValues;
                    }
                });
                Object winner = null;
                int winnerCount = 0;
                for (ModelDevEntry c : declaring) {
                    $i$f$mapValues2 = $i$f$mapValues2;
                    List<String> reasoningEffortValues = c.getReasoningEffortValues();
                    Intrinsics.checkNotNull(reasoningEffortValues);
                    Integer num = (Integer) counts.get(reasoningEffortValues);
                    int n = num != null ? num.intValue() : 0;
                    if (n > winnerCount) {
                        winnerCount = n;
                        winner = c.getReasoningEffortValues();
                    }
                }
                $i$f$mapValues = $i$f$mapValues2;
                List $this$firstOrNull$iv = declaring;
                Iterator it3 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it3.next();
                    ModelDevEntry it4 = (ModelDevEntry) element$iv;
                    Map counts2 = counts;
                    if (Intrinsics.areEqual(it4.getReasoningEffortValues(), winner)) {
                        break;
                    }
                    counts = counts2;
                }
                modelDevEntry = (ModelDevEntry) element$iv;
                if (modelDevEntry == null) {
                    modelDevEntry = (ModelDevEntry) CollectionsKt.first(declaring);
                }
            }
            destination$iv$iv.put(key, modelDevEntry);
            $this$mapValues$iv2 = $this$mapValues$iv;
            $i$f$mapValues2 = $i$f$mapValues;
            element$iv$iv = grouped2;
        }
        return destination$iv$iv;
    }

    private final Map<String, ModelDevEntry> stage2Index(Map<String, ProviderEntry> registry) {
        Map<String, ModelDevEntry> map = cachedStage2Index;
        if (map != null && stage2IndexBuiltFrom == cacheTimestamp && stage2IndexRegistry == registry) {
            return map;
        }
        Map<String, ModelDevEntry> mapBuildStage2Index$app_githubDebug = buildStage2Index$app_githubDebug(registry);
        cachedStage2Index = mapBuildStage2Index$app_githubDebug;
        stage2IndexBuiltFrom = cacheTimestamp;
        stage2IndexRegistry = registry;
        Log.i(TAG, "stage-2 index built: " + mapBuildStage2Index$app_githubDebug.size() + " normalized keys");
        return mapBuildStage2Index$app_githubDebug;
    }

    public final ModelDevEntry prefixMatch$app_githubDebug(String wanted, Map<String, ModelDevEntry> index) {
        Intrinsics.checkNotNullParameter(wanted, "wanted");
        Intrinsics.checkNotNullParameter(index, "index");
        List segments = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) wanted, new char[]{Soundex.SILENT_MARKER}, false, 0, 6, (Object) null));
        if (segments.size() <= 2) {
            return null;
        }
        while (segments.size() > 2) {
            segments.remove(segments.size() - 1);
            ModelDevEntry it = index.get(CollectionsKt.joinToString$default(segments, "-", null, null, 0, null, null, 62, null));
            if (it != null) {
                return it;
            }
        }
        return null;
    }

    public final List<String> normalizedPrefixes$app_githubDebug(String wanted) {
        Intrinsics.checkNotNullParameter(wanted, "wanted");
        List segments = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) wanted, new char[]{Soundex.SILENT_MARKER}, false, 0, 6, (Object) null));
        List out = new ArrayList();
        while (segments.size() >= 2) {
            out.add(CollectionsKt.joinToString$default(segments, "-", null, null, 0, null, null, 62, null));
            segments.remove(segments.size() - 1);
        }
        return out;
    }

    public final boolean isUnrecognizedProvider$app_githubDebug(String providerName) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        List<String> list = providerKeyMap.get(providerName);
        return list == null || list.isEmpty();
    }

    private final Map<String, ModelDevEntry> aggregateIndex(Map<String, ProviderEntry> registry) {
        Map<String, ModelDevEntry> map = cachedAggregateIndex;
        if (map != null && aggregateIndexBuiltFrom == cacheTimestamp && aggregateIndexRegistry == registry) {
            return map;
        }
        Map<String, ModelDevEntry> mapBuildAggregateIndex$app_githubDebug = buildAggregateIndex$app_githubDebug(registry);
        cachedAggregateIndex = mapBuildAggregateIndex$app_githubDebug;
        aggregateIndexBuiltFrom = cacheTimestamp;
        aggregateIndexRegistry = registry;
        Log.i(TAG, "aggregate index built: " + mapBuildAggregateIndex$app_githubDebug.size() + " prefixes");
        return mapBuildAggregateIndex$app_githubDebug;
    }

    public final Map<String, ModelDevEntry> buildAggregateIndex$app_githubDebug(Map<String, ProviderEntry> registry) {
        Object answer$iv;
        Intrinsics.checkNotNullParameter(registry, "registry");
        Map grouped = new LinkedHashMap();
        for (String provKey : CollectionsKt.sorted(registry.keySet())) {
            ProviderEntry prov = registry.get(provKey);
            if (prov != null) {
                for (String modelId : CollectionsKt.sorted(prov.getModels().keySet())) {
                    ModelDevEntry entry = prov.getModels().get(modelId);
                    if (entry != null) {
                        for (String prefix : CollectionsKt.distinct(CollectionsKt.plus((Collection) aliasCandidates$app_githubDebug(modelId), (Iterable) normalizedPrefixes$app_githubDebug(normalizedModelKey$app_githubDebug(modelId))))) {
                            Object value$iv = grouped.get(prefix);
                            if (value$iv == null) {
                                answer$iv = new ArrayList();
                                grouped.put(prefix, answer$iv);
                            } else {
                                answer$iv = value$iv;
                            }
                            ((List) answer$iv).add(entry);
                        }
                    }
                }
            }
        }
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(grouped.size()));
        Iterable $this$associateByTo$iv$iv$iv = grouped.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            Object key = it$iv$iv.getKey();
            Map.Entry entry2 = (Map.Entry) element$iv$iv$iv;
            String prefix2 = (String) entry2.getKey();
            destination$iv$iv.put(key, INSTANCE.aggregate$app_githubDebug((List) entry2.getValue(), prefix2));
        }
        return destination$iv$iv;
    }

    public final ModelDevEntry aggregate$app_githubDebug(List<ModelDevEntry> records, String id) {
        LinkedHashSet linkedHashSet;
        List listSorted;
        LinkedHashSet linkedHashSet2;
        List effortUnion;
        boolean z;
        Intrinsics.checkNotNullParameter(records, "records");
        Intrinsics.checkNotNullParameter(id, "id");
        Integer numValueOf = null;
        LinkedHashSet unionInput = new LinkedHashSet();
        LinkedHashSet unionOutput = new LinkedHashSet();
        List effortUnion2 = new ArrayList();
        Iterator<ModelDevEntry> it = records.iterator();
        Integer numValueOf2 = null;
        boolean anyReasoning = false;
        boolean sawReasoning = false;
        String interleaved = null;
        boolean sawEffort = false;
        boolean anyDeclaresNoEffort = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ModelDevEntry r = it.next();
            Integer contextWindow = r.getContextWindow();
            if (contextWindow != null) {
                int it2 = contextWindow.intValue();
                numValueOf = Integer.valueOf(Math.max(numValueOf != null ? numValueOf.intValue() : it2, it2));
            }
            Integer maxOutputTokens = r.getMaxOutputTokens();
            if (maxOutputTokens != null) {
                int it3 = maxOutputTokens.intValue();
                numValueOf2 = Integer.valueOf(Math.max(numValueOf2 != null ? numValueOf2.intValue() : it3, it3));
            }
            Boolean reasoning = r.getReasoning();
            if (reasoning != null) {
                boolean anyReasoning2 = anyReasoning || reasoning.booleanValue();
                anyReasoning = anyReasoning2;
                sawReasoning = true;
            }
            List<String> inputModalities = r.getInputModalities();
            if (inputModalities != null) {
                unionInput.addAll(inputModalities);
            }
            List<String> outputModalities = r.getOutputModalities();
            if (outputModalities != null) {
                unionOutput.addAll(outputModalities);
            }
            if (interleaved == null) {
                interleaved = r.getInterleavedField();
            }
            List<String> reasoningEffortValues = r.getReasoningEffortValues();
            if (reasoningEffortValues != null) {
                for (String v : reasoningEffortValues) {
                    if (!effortUnion2.contains(v)) {
                        effortUnion2.add(v);
                    }
                }
                sawEffort = true;
            }
            if (r.getDeclaresNoEffortTiers()) {
                anyDeclaresNoEffort = true;
            }
        }
        Boolean boolValueOf = sawReasoning ? Boolean.valueOf(anyReasoning) : null;
        if (unionInput.isEmpty()) {
            linkedHashSet = null;
        }
        if (linkedHashSet != null) {
            linkedHashSet = unionInput;
            listSorted = CollectionsKt.sorted(linkedHashSet);
        } else {
            linkedHashSet = unionInput;
            listSorted = null;
        }
        if (unionOutput.isEmpty()) {
            linkedHashSet2 = null;
        }
        List listSorted2 = linkedHashSet2 != null ? CollectionsKt.sorted(linkedHashSet2) : null;
        if (sawEffort) {
            linkedHashSet2 = unionOutput;
            effortUnion = effortUnion2;
        } else {
            linkedHashSet2 = unionOutput;
            effortUnion = null;
        }
        if (!anyDeclaresNoEffort || sawEffort) {
            linkedHashSet2 = unionOutput;
            linkedHashSet2 = unionOutput;
            z = false;
        } else {
            z = true;
        }
        return new ModelDevEntry(id, null, null, numValueOf, numValueOf2, boolValueOf, interleaved, listSorted, listSorted2, effortUnion, z, null, null);
    }

    public final LLMModel applyDevData$app_githubDebug(LLMModel model, ModelDevEntry devModel) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(devModel, "devModel");
        boolean keepReported = Intrinsics.areEqual((Object) model.getLimitsReportedByEndpoint(), (Object) true);
        if (keepReported) {
            Integer contextWindow = model.getContextWindow();
            if (contextWindow == null) {
                contextWindow = devModel.getContextWindow();
            }
            num = contextWindow;
        } else {
            Integer contextWindow2 = devModel.getContextWindow();
            if (contextWindow2 == null) {
                contextWindow2 = model.getContextWindow();
            }
            num = contextWindow2;
        }
        if (keepReported) {
            Integer maxOutputTokens = model.getMaxOutputTokens();
            if (maxOutputTokens == null) {
                maxOutputTokens = devModel.getMaxOutputTokens();
            }
            num2 = maxOutputTokens;
        } else {
            Integer maxOutputTokens2 = devModel.getMaxOutputTokens();
            if (maxOutputTokens2 == null) {
                maxOutputTokens2 = model.getMaxOutputTokens();
            }
            num2 = maxOutputTokens2;
        }
        Boolean reasoning = devModel.getReasoning();
        if (reasoning == null) {
            reasoning = model.getSupportsReasoning();
        }
        Boolean bool = reasoning;
        String interleavedField = devModel.getInterleavedField();
        if (interleavedField == null) {
            interleavedField = model.getInterleavedReasoningField();
        }
        String str = interleavedField;
        List<String> inputModalities = devModel.getInputModalities();
        if (inputModalities == null) {
            inputModalities = model.getInputModalities();
        }
        List<String> list = inputModalities;
        List<String> outputModalities = devModel.getOutputModalities();
        if (outputModalities == null) {
            outputModalities = model.getOutputModalities();
        }
        List<String> list2 = outputModalities;
        List<String> reasoningEffortValues = devModel.getReasoningEffortValues();
        if (reasoningEffortValues == null) {
            reasoningEffortValues = model.getReasoningEffortValues();
        }
        return model.copy((13221 & 1) != 0 ? model.id : null, (13221 & 2) != 0 ? model.displayName : null, (13221 & 4) != 0 ? model.provider : null, (13221 & 8) != 0 ? model.contextWindow : num, (13221 & 16) != 0 ? model.maxOutputTokens : num2, (13221 & 32) != 0 ? model.limitsReportedByEndpoint : null, (13221 & 64) != 0 ? model.supportsReasoning : bool, (13221 & 128) != 0 ? model.interleavedReasoningField : str, (13221 & 256) != 0 ? model.reasoningEffortValues : reasoningEffortValues, (13221 & 512) != 0 ? model.declaresNoEffortTiers : devModel.getDeclaresNoEffortTiers() ? true : model.getDeclaresNoEffortTiers(), (13221 & 1024) != 0 ? model.inputModalities : list, (13221 & 2048) != 0 ? model.outputModalities : list2, (13221 & 4096) != 0 ? model.voiceRole : null, (13221 & 8192) != 0 ? model.serviceTiers : null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<LLMModel> buildModels(ProviderEntry provider) {
        String family;
        Iterable $this$mapNotNull$iv = provider.getModels().values();
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            ModelDevEntry model = (ModelDevEntry) element$iv$iv$iv;
            String family2 = model.getFamily();
            if (family2 != null) {
                family = family2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(family, "toLowerCase(...)");
                if (family == null) {
                    family = "";
                }
            } else {
                family = "";
            }
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            Object lLMModel = null;
            if (!StringsKt.contains$default((CharSequence) family, (CharSequence) "embedding", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) family, (CharSequence) "moderation", false, 2, (Object) null)) {
                String id = model.getId();
                String name = model.getName();
                if (name == null) {
                    name = model.getId();
                }
                String str = name;
                String name2 = provider.getName();
                if (name2 == null) {
                    name2 = provider.getId();
                }
                lLMModel = new LLMModel(id, str, name2, model.getContextWindow(), model.getMaxOutputTokens(), (Boolean) null, model.getReasoning(), model.getInterleavedField(), (List) model.getReasoningEffortValues(), (Boolean) (model.getDeclaresNoEffortTiers() ? true : null), (List) model.getInputModalities(), (List) model.getOutputModalities(), (String) null, (List) null, 12320, (DefaultConstructorMarker) null);
            }
            if (lLMModel != null) {
                Object it$iv$iv = lLMModel;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
        }
        return (List) destination$iv$iv;
    }

    private final List<String> normalizedCandidates(String url) {
        String stripped = stripTrailingSlash(url);
        List<String> listMutableListOf = CollectionsKt.mutableListOf(stripped);
        if (StringsKt.endsWith$default(stripped, "/v1", false, 2, (Object) null)) {
            listMutableListOf.add(StringsKt.dropLast(stripped, 3));
        } else {
            listMutableListOf.add(stripped + "/v1");
        }
        return listMutableListOf;
    }

    private final String stripTrailingSlash(String s) {
        String r = s;
        while (StringsKt.endsWith$default(r, "/", false, 2, (Object) null)) {
            r = StringsKt.dropLast(r, 1);
        }
        return r;
    }

    private final String extractHost(String urlString) {
        try {
            String host = new URL(stripTrailingSlash(urlString)).getHost();
            if (host == null) {
                return null;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        } catch (Exception e) {
            return null;
        }
    }

    public final Map<String, ProviderEntry> registrySnapshot() {
        Map<String, ProviderEntry> mapLoadRegistry = loadRegistry();
        return mapLoadRegistry == null ? MapsKt.emptyMap() : mapLoadRegistry;
    }

    private final synchronized Map<String, ProviderEntry> loadRegistry() {
        Map<String, ProviderEntry> map = cachedRegistry;
        if (map != null && System.currentTimeMillis() - cacheTimestamp < CACHE_TTL_MS) {
            return map;
        }
        if (map != null) {
            scheduleBackgroundRefresh();
            return map;
        }
        Pair<Map<String, ProviderEntry>, Long> pairLoadDiskCache = loadDiskCache();
        if (pairLoadDiskCache != null) {
            Map<String, ProviderEntry> mapComponent1 = pairLoadDiskCache.component1();
            long diskDate = pairLoadDiskCache.component2().longValue();
            cachedRegistry = mapComponent1;
            cacheTimestamp = diskDate;
            fetchedAt = diskDate;
            if (System.currentTimeMillis() - diskDate >= CACHE_TTL_MS) {
                scheduleBackgroundRefresh();
            }
            return mapComponent1;
        }
        Map<String, ProviderEntry> mapLoadBundledRegistry = loadBundledRegistry();
        if (mapLoadBundledRegistry == null) {
            return null;
        }
        cachedRegistry = mapLoadBundledRegistry;
        cacheTimestamp = System.currentTimeMillis();
        scheduleBackgroundRefresh();
        return mapLoadBundledRegistry;
    }

    private final void scheduleBackgroundRefresh() {
        if (isRefreshing.compareAndSet(false, true)) {
            Thread $this$scheduleBackgroundRefresh_u24lambda_u2429 = new Thread(new Runnable() { // from class: com.openminis.app.provider.ModelsDevApi$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ModelsDevApi.scheduleBackgroundRefresh$lambda$28();
                }
            });
            $this$scheduleBackgroundRefresh_u24lambda_u2429.setName(ThreadNames.INSTANCE.of("modelsdev"));
            $this$scheduleBackgroundRefresh_u24lambda_u2429.setDaemon(true);
            $this$scheduleBackgroundRefresh_u24lambda_u2429.setPriority(1);
            $this$scheduleBackgroundRefresh_u24lambda_u2429.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleBackgroundRefresh$lambda$28() {
        try {
            INSTANCE.refreshFromNetwork();
        } finally {
            isRefreshing.set(false);
        }
    }

    private final void refreshFromNetwork() {
        String body;
        try {
            Request request = new Request.Builder().url(SOURCE_URL).build();
            Response response = NetworkHttp.INSTANCE.client("default", client).newCall(request).execute();
            if (!response.isSuccessful()) {
                Log.e(TAG, "models.dev HTTP error: " + response.code());
                response.close();
                return;
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null && (body = responseBodyBody.string()) != null) {
                response.close();
                Map<String, ProviderEntry> registry$app_githubDebug = parseRegistry$app_githubDebug(body);
                if (registry$app_githubDebug != null) {
                    synchronized (this) {
                        cachedRegistry = registry$app_githubDebug;
                        cacheTimestamp = System.currentTimeMillis();
                        fetchedAt = cacheTimestamp;
                        Unit unit = Unit.INSTANCE;
                    }
                    saveDiskCache(body);
                    Log.d(TAG, "Background-refreshed models.dev registry: " + registry$app_githubDebug.size() + " providers");
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to fetch models.dev: " + e.getMessage());
        }
    }

    public final Map<String, ProviderEntry> parseRegistry$app_githubDebug(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            JSONObject json = new JSONObject(jsonStr);
            Map result = new LinkedHashMap();
            Iterator<String> itKeys = json.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject provObj = json.optJSONObject(key);
                if (provObj != null) {
                    Intrinsics.checkNotNull(key);
                    ProviderEntry entry = parseProviderEntry(key, provObj);
                    if (entry != null) {
                        result.put(key, entry);
                    }
                }
            }
            if (result.isEmpty()) {
                return null;
            }
            return result;
        } catch (Exception e) {
            Log.e(TAG, "Failed to parse models.dev JSON: " + e.getMessage());
            return null;
        }
    }

    private final ProviderEntry parseProviderEntry(String id, JSONObject obj) {
        String strOptString = obj.optString(HintConstants.AUTOFILL_HINT_NAME, "");
        String str = null;
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        String name = strOptString;
        String strOptString2 = obj.optString("api", "");
        if (!(strOptString2.length() == 0)) {
            str = strOptString2;
        }
        String api = str;
        JSONObject modelsObj = obj.optJSONObject("models");
        if (modelsObj == null) {
            return new ProviderEntry(id, name, api, MapsKt.emptyMap());
        }
        Map models = new LinkedHashMap();
        Iterator<String> itKeys = modelsObj.keys();
        while (itKeys.hasNext()) {
            String modelKey = itKeys.next();
            JSONObject modelObj = modelsObj.optJSONObject(modelKey);
            if (modelObj != null) {
                Intrinsics.checkNotNull(modelKey);
                models.put(modelKey, parseModelDevEntry(modelKey, modelObj));
            }
        }
        return new ProviderEntry(id, name, api, models);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Multi-variable type inference failed */
    private final ModelDevEntry parseModelDevEntry(String id, JSONObject obj) {
        Integer contextWindow;
        Integer maxOutputTokens;
        String interleavedField;
        boolean z;
        Double d;
        int i;
        JSONArray arr;
        boolean z2;
        String strOptString = obj.optString(HintConstants.AUTOFILL_HINT_NAME, "");
        boolean z3 = true;
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        String name = strOptString;
        String strOptString2 = obj.optString("family", "");
        if (strOptString2.length() == 0) {
            strOptString2 = null;
        }
        String family = strOptString2;
        JSONObject limitObj = obj.optJSONObject("limit");
        if (limitObj != null) {
            Integer numValueOf = Integer.valueOf(limitObj.optInt("context", 0));
            if ((numValueOf.intValue() > 0 ? 1 : 0) != 0) {
                contextWindow = numValueOf;
            } else {
                contextWindow = null;
            }
        } else {
            contextWindow = null;
        }
        if (limitObj != null) {
            Integer numValueOf2 = Integer.valueOf(limitObj.optInt("output", 0));
            if ((numValueOf2.intValue() > 0 ? 1 : 0) != 0) {
                maxOutputTokens = numValueOf2;
            } else {
                maxOutputTokens = null;
            }
        } else {
            maxOutputTokens = null;
        }
        Boolean reasoning = obj.has("reasoning") ? Boolean.valueOf(obj.optBoolean("reasoning")) : null;
        if (obj.has("interleaved")) {
            Object interleaved = obj.opt("interleaved");
            if (interleaved instanceof JSONObject) {
                String strOptString3 = ((JSONObject) interleaved).optString("field", "");
                if (strOptString3.length() == 0) {
                    strOptString3 = null;
                }
                String interleavedField2 = strOptString3;
                interleavedField = interleavedField2;
            } else if (interleaved instanceof Boolean) {
                if (((Boolean) interleaved).booleanValue()) {
                    interleavedField = "reasoning_content";
                } else {
                    interleavedField = null;
                }
            } else if (Intrinsics.areEqual(interleaved, (Object) true)) {
                interleavedField = "reasoning_content";
            } else {
                interleavedField = null;
            }
        } else {
            interleavedField = null;
        }
        JSONObject modalitiesObj = obj.optJSONObject("modalities");
        List<String> modelDevEntry$parseArray = parseModelDevEntry$parseArray(modalitiesObj, "input");
        List<String> modelDevEntry$parseArray2 = parseModelDevEntry$parseArray(modalitiesObj, "output");
        Ref.ObjectRef reasoningEffortValues = new Ref.ObjectRef();
        JSONArray reasoningOptions = obj.optJSONArray("reasoning_options");
        if (reasoningOptions != null) {
            JSONArray arr2 = reasoningOptions;
            int i2 = 0;
            int length = arr2.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = z3;
                    break;
                }
                JSONObject opt = arr2.optJSONObject(i3);
                if (opt == null) {
                    i = length;
                    z2 = z3;
                    arr = arr2;
                } else {
                    i = length;
                    arr = arr2;
                    if (Intrinsics.areEqual(opt.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "effort")) {
                        JSONArray vals = opt.optJSONArray("values");
                        if (vals != null) {
                            List out = new ArrayList();
                            int length2 = vals.length();
                            int j = 0;
                            while (j < length2) {
                                String it = vals.optString(j, "");
                                Intrinsics.checkNotNull(it);
                                if (!(it.length() > 0)) {
                                    it = null;
                                }
                                if (it != null) {
                                    String lowerCase = it.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    out.add(lowerCase);
                                }
                                j++;
                                length2 = length2;
                                vals = vals;
                            }
                            z = true;
                            reasoningEffortValues.element = Boolean.valueOf(out.isEmpty() ^ true).booleanValue() ? out : 0;
                            break;
                        }
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                }
                i3++;
                z3 = z2;
                arr2 = arr;
                length = i;
                i2 = i2;
            }
        } else {
            z = true;
        }
        boolean declaresNoEffortTiers = (reasoningOptions == null || reasoningEffortValues.element != 0) ? false : z;
        List list = (List) reasoningEffortValues.element;
        String strOptString4 = obj.optString("release_date", "");
        if (strOptString4.length() != 0) {
            z = false;
        }
        if (z) {
            strOptString4 = null;
        }
        String str = strOptString4;
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("cost");
        if (jSONObjectOptJSONObject != null) {
            Double dValueOf = Double.valueOf(jSONObjectOptJSONObject.optDouble("output", Double.NaN));
            d = !Double.isNaN(dValueOf.doubleValue()) ? dValueOf : null;
        } else {
            d = null;
        }
        return new ModelDevEntry(id, name, family, contextWindow, maxOutputTokens, reasoning, interleavedField, modelDevEntry$parseArray, modelDevEntry$parseArray2, list, declaresNoEffortTiers, str, d);
    }

    private static final List<String> parseModelDevEntry$parseArray(JSONObject modalitiesObj, String key) {
        JSONArray arr;
        if (modalitiesObj == null || (arr = modalitiesObj.optJSONArray(key)) == null) {
            return null;
        }
        List out = new ArrayList();
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            String p0 = arr.optString(i, "");
            Intrinsics.checkNotNull(p0);
            if (!(p0.length() > 0)) {
                p0 = null;
            }
            if (p0 != null) {
                out.add(p0);
            }
        }
        if (out.isEmpty()) {
            return null;
        }
        return out;
    }

    private final Map<String, ProviderEntry> loadBundledRegistry() {
        Context ctx = appContext;
        if (ctx == null) {
            return null;
        }
        try {
            InputStream inputStreamOpen = ctx.getAssets().open("models-dev-api.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            String jsonStr = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
            Map<String, ProviderEntry> registry$app_githubDebug = parseRegistry$app_githubDebug(jsonStr);
            Log.d(TAG, "Loaded bundled models.dev registry: " + (registry$app_githubDebug != null ? registry$app_githubDebug.size() : 0) + " providers");
            return registry$app_githubDebug;
        } catch (Exception e) {
            Log.e(TAG, "Failed to load bundled models-dev-api.json: " + e.getMessage());
            return null;
        }
    }

    private final File getCacheFile() {
        Context ctx = appContext;
        if (ctx == null) {
            return null;
        }
        File dir = new File(ctx.getCacheDir(), "models-dev-cache");
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, "api.json");
    }

    private final Pair<Map<String, ProviderEntry>, Long> loadDiskCache() {
        File file = getCacheFile();
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            String jsonStr = FilesKt.readText$default(file, null, 1, null);
            Map<String, ProviderEntry> registry$app_githubDebug = parseRegistry$app_githubDebug(jsonStr);
            if (registry$app_githubDebug == null) {
                return null;
            }
            return new Pair<>(registry$app_githubDebug, Long.valueOf(file.lastModified()));
        } catch (Exception e) {
            return null;
        }
    }

    private final void saveDiskCache(String jsonStr) {
        File file = getCacheFile();
        if (file == null) {
            return;
        }
        try {
            FilesKt.writeText$default(file, jsonStr, null, 2, null);
        } catch (Exception e) {
            Log.e(TAG, "Failed to save disk cache: " + e.getMessage());
        }
    }

    /* JADX INFO: compiled from: ModelsDevApi.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/provider/ModelsDevApi$ProviderEntry;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "api", "models", "", "Lcom/openminis/app/provider/ModelsDevApi$ModelDevEntry;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getApi", "getModels", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ProviderEntry {
        public static final int $stable = 8;
        private final String api;
        private final String id;
        private final Map<String, ModelDevEntry> models;
        private final String name;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProviderEntry copy$default(ProviderEntry providerEntry, String str, String str2, String str3, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = providerEntry.id;
            }
            if ((i & 2) != 0) {
                str2 = providerEntry.name;
            }
            if ((i & 4) != 0) {
                str3 = providerEntry.api;
            }
            if ((i & 8) != 0) {
                map = providerEntry.models;
            }
            return providerEntry.copy(str, str2, str3, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApi() {
            return this.api;
        }

        public final Map<String, ModelDevEntry> component4() {
            return this.models;
        }

        public final ProviderEntry copy(String id, String name, String api, Map<String, ModelDevEntry> models) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(models, "models");
            return new ProviderEntry(id, name, api, models);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProviderEntry)) {
                return false;
            }
            ProviderEntry providerEntry = (ProviderEntry) other;
            return Intrinsics.areEqual(this.id, providerEntry.id) && Intrinsics.areEqual(this.name, providerEntry.name) && Intrinsics.areEqual(this.api, providerEntry.api) && Intrinsics.areEqual(this.models, providerEntry.models);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.api != null ? this.api.hashCode() : 0)) * 31) + this.models.hashCode();
        }

        public String toString() {
            return "ProviderEntry(id=" + this.id + ", name=" + this.name + ", api=" + this.api + ", models=" + this.models + ")";
        }

        public ProviderEntry(String id, String name, String api, Map<String, ModelDevEntry> models) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(models, "models");
            this.id = id;
            this.name = name;
            this.api = api;
            this.models = models;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getApi() {
            return this.api;
        }

        public final Map<String, ModelDevEntry> getModels() {
            return this.models;
        }
    }

    /* JADX INFO: compiled from: ModelsDevApi.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010*J¸\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0007HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0010\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*¨\u0006?"}, d2 = {"Lcom/openminis/app/provider/ModelsDevApi$ModelDevEntry;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "family", "contextWindow", "", "maxOutputTokens", "reasoning", "", "interleavedField", "inputModalities", "", "outputModalities", "reasoningEffortValues", "declaresNoEffortTiers", "releaseDate", "outputCost", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/Double;)V", "getId", "()Ljava/lang/String;", "getName", "getFamily", "getContextWindow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxOutputTokens", "getReasoning", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInterleavedField", "getInputModalities", "()Ljava/util/List;", "getOutputModalities", "getReasoningEffortValues", "getDeclaresNoEffortTiers", "()Z", "getReleaseDate", "getOutputCost", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;Ljava/lang/Double;)Lcom/openminis/app/provider/ModelsDevApi$ModelDevEntry;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ModelDevEntry {
        public static final int $stable = 8;
        private final Integer contextWindow;
        private final boolean declaresNoEffortTiers;
        private final String family;
        private final String id;
        private final List<String> inputModalities;
        private final String interleavedField;
        private final Integer maxOutputTokens;
        private final String name;
        private final Double outputCost;
        private final List<String> outputModalities;
        private final Boolean reasoning;
        private final List<String> reasoningEffortValues;
        private final String releaseDate;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<String> component10() {
            return this.reasoningEffortValues;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getDeclaresNoEffortTiers() {
            return this.declaresNoEffortTiers;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getReleaseDate() {
            return this.releaseDate;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Double getOutputCost() {
            return this.outputCost;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFamily() {
            return this.family;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getContextWindow() {
            return this.contextWindow;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getReasoning() {
            return this.reasoning;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getInterleavedField() {
            return this.interleavedField;
        }

        public final List<String> component8() {
            return this.inputModalities;
        }

        public final List<String> component9() {
            return this.outputModalities;
        }

        public final ModelDevEntry copy(String id, String name, String family, Integer contextWindow, Integer maxOutputTokens, Boolean reasoning, String interleavedField, List<String> inputModalities, List<String> outputModalities, List<String> reasoningEffortValues, boolean declaresNoEffortTiers, String releaseDate, Double outputCost) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ModelDevEntry(id, name, family, contextWindow, maxOutputTokens, reasoning, interleavedField, inputModalities, outputModalities, reasoningEffortValues, declaresNoEffortTiers, releaseDate, outputCost);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelDevEntry)) {
                return false;
            }
            ModelDevEntry modelDevEntry = (ModelDevEntry) other;
            return Intrinsics.areEqual(this.id, modelDevEntry.id) && Intrinsics.areEqual(this.name, modelDevEntry.name) && Intrinsics.areEqual(this.family, modelDevEntry.family) && Intrinsics.areEqual(this.contextWindow, modelDevEntry.contextWindow) && Intrinsics.areEqual(this.maxOutputTokens, modelDevEntry.maxOutputTokens) && Intrinsics.areEqual(this.reasoning, modelDevEntry.reasoning) && Intrinsics.areEqual(this.interleavedField, modelDevEntry.interleavedField) && Intrinsics.areEqual(this.inputModalities, modelDevEntry.inputModalities) && Intrinsics.areEqual(this.outputModalities, modelDevEntry.outputModalities) && Intrinsics.areEqual(this.reasoningEffortValues, modelDevEntry.reasoningEffortValues) && this.declaresNoEffortTiers == modelDevEntry.declaresNoEffortTiers && Intrinsics.areEqual(this.releaseDate, modelDevEntry.releaseDate) && Intrinsics.areEqual((Object) this.outputCost, (Object) modelDevEntry.outputCost);
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.id.hashCode() * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.family == null ? 0 : this.family.hashCode())) * 31) + (this.contextWindow == null ? 0 : this.contextWindow.hashCode())) * 31) + (this.maxOutputTokens == null ? 0 : this.maxOutputTokens.hashCode())) * 31) + (this.reasoning == null ? 0 : this.reasoning.hashCode())) * 31) + (this.interleavedField == null ? 0 : this.interleavedField.hashCode())) * 31) + (this.inputModalities == null ? 0 : this.inputModalities.hashCode())) * 31) + (this.outputModalities == null ? 0 : this.outputModalities.hashCode())) * 31) + (this.reasoningEffortValues == null ? 0 : this.reasoningEffortValues.hashCode())) * 31) + Boolean.hashCode(this.declaresNoEffortTiers)) * 31) + (this.releaseDate == null ? 0 : this.releaseDate.hashCode())) * 31) + (this.outputCost != null ? this.outputCost.hashCode() : 0);
        }

        public String toString() {
            return "ModelDevEntry(id=" + this.id + ", name=" + this.name + ", family=" + this.family + ", contextWindow=" + this.contextWindow + ", maxOutputTokens=" + this.maxOutputTokens + ", reasoning=" + this.reasoning + ", interleavedField=" + this.interleavedField + ", inputModalities=" + this.inputModalities + ", outputModalities=" + this.outputModalities + ", reasoningEffortValues=" + this.reasoningEffortValues + ", declaresNoEffortTiers=" + this.declaresNoEffortTiers + ", releaseDate=" + this.releaseDate + ", outputCost=" + this.outputCost + ")";
        }

        public ModelDevEntry(String id, String name, String family, Integer contextWindow, Integer maxOutputTokens, Boolean reasoning, String interleavedField, List<String> list, List<String> list2, List<String> list3, boolean declaresNoEffortTiers, String releaseDate, Double outputCost) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.name = name;
            this.family = family;
            this.contextWindow = contextWindow;
            this.maxOutputTokens = maxOutputTokens;
            this.reasoning = reasoning;
            this.interleavedField = interleavedField;
            this.inputModalities = list;
            this.outputModalities = list2;
            this.reasoningEffortValues = list3;
            this.declaresNoEffortTiers = declaresNoEffortTiers;
            this.releaseDate = releaseDate;
            this.outputCost = outputCost;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ModelDevEntry(String str, String str2, String str3, Integer num, Integer num2, Boolean bool, String str4, List list, List list2, List list3, boolean z, String str5, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i & 1024) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(str, str2, str3, num, num2, bool, str4, list, list2, list3, z2, str5, d);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getFamily() {
            return this.family;
        }

        public final Integer getContextWindow() {
            return this.contextWindow;
        }

        public final Integer getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        public final Boolean getReasoning() {
            return this.reasoning;
        }

        public final String getInterleavedField() {
            return this.interleavedField;
        }

        public final List<String> getInputModalities() {
            return this.inputModalities;
        }

        public final List<String> getOutputModalities() {
            return this.outputModalities;
        }

        public final List<String> getReasoningEffortValues() {
            return this.reasoningEffortValues;
        }

        public final boolean getDeclaresNoEffortTiers() {
            return this.declaresNoEffortTiers;
        }

        public final String getReleaseDate() {
            return this.releaseDate;
        }

        public final Double getOutputCost() {
            return this.outputCost;
        }
    }
}
