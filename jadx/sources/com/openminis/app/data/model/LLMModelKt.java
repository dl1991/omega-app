package com.openminis.app.data.model;

import com.mibot.core.verify.Verifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LLMModel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u001a&\u0010\u000f\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0003\u0018\u00010\u0010*\u00020\nH\u0002\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001d\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001d\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"normalizeModalityName", "", "normalizeModalities", "", "VISION_INPUT", "FULL_MULTIMODAL_INPUT", "PROVIDER_DEFAULT_INPUT_MODALITIES", "", "PROVIDER_DEFAULT_OUTPUT_MODALITIES", "effectiveInputModalities", "Lcom/openminis/app/data/model/LLMModel;", "getEffectiveInputModalities", "(Lcom/openminis/app/data/model/LLMModel;)Ljava/util/List;", "effectiveOutputModalities", "getEffectiveOutputModalities", "inferredMediaGen", "Lkotlin/Pair;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LLMModelKt {
    private static final List<String> VISION_INPUT = CollectionsKt.listOf((Object[]) new String[]{"text", Verifier.IMAGE, "pdf"});
    private static final List<String> FULL_MULTIMODAL_INPUT = CollectionsKt.listOf((Object[]) new String[]{"text", Verifier.IMAGE, "pdf", "audio", "video"});
    private static final Map<String, List<String>> PROVIDER_DEFAULT_INPUT_MODALITIES = MapsKt.mapOf(TuplesKt.to("Anthropic", VISION_INPUT), TuplesKt.to("OpenAI", VISION_INPUT), TuplesKt.to("OpenRouter", VISION_INPUT), TuplesKt.to("Google", FULL_MULTIMODAL_INPUT), TuplesKt.to("Google Gemini", FULL_MULTIMODAL_INPUT), TuplesKt.to("xAI", VISION_INPUT), TuplesKt.to("xAI (Grok)", VISION_INPUT), TuplesKt.to("Kimi", VISION_INPUT), TuplesKt.to("Kimi Code", VISION_INPUT), TuplesKt.to("GitHub Copilot", VISION_INPUT));
    private static final Map<String, List<String>> PROVIDER_DEFAULT_OUTPUT_MODALITIES = MapsKt.mapOf(TuplesKt.to("Anthropic", CollectionsKt.listOf("text")), TuplesKt.to("OpenAI", CollectionsKt.listOf("text")), TuplesKt.to("OpenRouter", CollectionsKt.listOf("text")), TuplesKt.to("Google", CollectionsKt.listOf("text")), TuplesKt.to("Google Gemini", CollectionsKt.listOf("text")), TuplesKt.to("xAI", CollectionsKt.listOf("text")), TuplesKt.to("xAI (Grok)", CollectionsKt.listOf("text")), TuplesKt.to("Kimi", CollectionsKt.listOf("text")), TuplesKt.to("Kimi Code", CollectionsKt.listOf("text")), TuplesKt.to("GitHub Copilot", CollectionsKt.listOf("text")));

    public static final String normalizeModalityName(String $this$normalizeModalityName) {
        Intrinsics.checkNotNullParameter($this$normalizeModalityName, "<this>");
        String lowerCase = $this$normalizeModalityName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.removeSuffix(StringsKt.removeSuffix(lowerCase, (CharSequence) "_input"), (CharSequence) "_output");
    }

    public static final List<String> normalizeModalities(List<String> list) {
        if (list == null) {
            return null;
        }
        List<String> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(normalizeModalityName(it));
        }
        List<String> listDistinct = CollectionsKt.distinct((List) destination$iv$iv);
        if (listDistinct == null || listDistinct.isEmpty()) {
            return null;
        }
        return listDistinct;
    }

    public static final List<String> getEffectiveInputModalities(LLMModel $this$effectiveInputModalities) {
        Intrinsics.checkNotNullParameter($this$effectiveInputModalities, "<this>");
        List<String> listNormalizeModalities = normalizeModalities($this$effectiveInputModalities.getInputModalities());
        if (listNormalizeModalities != null) {
            return listNormalizeModalities;
        }
        Pair<List<String>, List<String>> pairInferredMediaGen = inferredMediaGen($this$effectiveInputModalities);
        List<String> first = pairInferredMediaGen != null ? pairInferredMediaGen.getFirst() : null;
        return first == null ? PROVIDER_DEFAULT_INPUT_MODALITIES.get($this$effectiveInputModalities.getProvider()) : first;
    }

    public static final List<String> getEffectiveOutputModalities(LLMModel $this$effectiveOutputModalities) {
        Intrinsics.checkNotNullParameter($this$effectiveOutputModalities, "<this>");
        List<String> listNormalizeModalities = normalizeModalities($this$effectiveOutputModalities.getOutputModalities());
        if (listNormalizeModalities != null) {
            return listNormalizeModalities;
        }
        Pair<List<String>, List<String>> pairInferredMediaGen = inferredMediaGen($this$effectiveOutputModalities);
        List<String> second = pairInferredMediaGen != null ? pairInferredMediaGen.getSecond() : null;
        return second == null ? PROVIDER_DEFAULT_OUTPUT_MODALITIES.get($this$effectiveOutputModalities.getProvider()) : second;
    }

    private static final Pair<List<String>, List<String>> inferredMediaGen(LLMModel $this$inferredMediaGen) {
        if (normalizeModalities($this$inferredMediaGen.getInputModalities()) == null && normalizeModalities($this$inferredMediaGen.getOutputModalities()) == null) {
            return MediaGenModality.INSTANCE.infer($this$inferredMediaGen.getId(), $this$inferredMediaGen.getDisplayName());
        }
        return null;
    }
}
