package com.openminis.app.provider;

import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingLevelCatalog.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\u0001*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"catalogMaxThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "Lcom/openminis/app/data/model/LLMModel;", "getCatalogMaxThinkingLevel", "(Lcom/openminis/app/data/model/LLMModel;)Lcom/openminis/app/data/model/ThinkingLevel;", "selectableThinkingLevels", "", "getSelectableThinkingLevels", "(Lcom/openminis/app/data/model/LLMModel;)Ljava/util/List;", "effectiveMaxThinkingLevel", "Lcom/openminis/app/data/model/ModelEntry;", "getEffectiveMaxThinkingLevel", "(Lcom/openminis/app/data/model/ModelEntry;)Lcom/openminis/app/data/model/ThinkingLevel;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ThinkingLevelCatalogKt {
    public static final ThinkingLevel getCatalogMaxThinkingLevel(LLMModel $this$catalogMaxThinkingLevel) {
        Intrinsics.checkNotNullParameter($this$catalogMaxThinkingLevel, "<this>");
        if (Intrinsics.areEqual((Object) $this$catalogMaxThinkingLevel.getSupportsReasoning(), (Object) false)) {
            return ThinkingLevel.OFF;
        }
        ThinkingLevel ruleTop = ThinkingLevelCatalog.INSTANCE.declaredMaxLevel($this$catalogMaxThinkingLevel.getId());
        ThinkingLevel declaredTop = (ThinkingLevel) CollectionsKt.lastOrNull((List) getSelectableThinkingLevels($this$catalogMaxThinkingLevel));
        if (declaredTop != null) {
            return (ruleTop == null || ruleTop.getRank() <= declaredTop.getRank()) ? declaredTop : ruleTop;
        }
        return ruleTop == null ? ThinkingLevel.XHIGH : ruleTop;
    }

    public static final List<ThinkingLevel> getSelectableThinkingLevels(LLMModel $this$selectableThinkingLevels) {
        Intrinsics.checkNotNullParameter($this$selectableThinkingLevels, "<this>");
        Iterable reasoningEffortValues = $this$selectableThinkingLevels.getReasoningEffortValues();
        List<String> list = (Collection) reasoningEffortValues;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable mapping = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("low", ThinkingLevel.LOW), TuplesKt.to("medium", ThinkingLevel.MEDIUM), TuplesKt.to("high", ThinkingLevel.HIGH), TuplesKt.to("xhigh", ThinkingLevel.XHIGH), TuplesKt.to("max", ThinkingLevel.MAX)});
        Iterable $this$map$iv = reasoningEffortValues;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            String lowerCase = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            destination$iv$iv.add(lowerCase);
        }
        Set set = CollectionsKt.toSet((List) destination$iv$iv);
        Iterable $this$filter$iv = mapping;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it2 = (Pair) element$iv$iv;
            if (set.contains(it2.getFirst())) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            Pair it3 = (Pair) item$iv$iv2;
            destination$iv$iv3.add((ThinkingLevel) it3.getSecond());
        }
        return (List) destination$iv$iv3;
    }

    public static final ThinkingLevel getEffectiveMaxThinkingLevel(ModelEntry $this$effectiveMaxThinkingLevel) {
        Intrinsics.checkNotNullParameter($this$effectiveMaxThinkingLevel, "<this>");
        ThinkingLevel maxThinkingLevel = $this$effectiveMaxThinkingLevel.getOverrides().getMaxThinkingLevel();
        return maxThinkingLevel == null ? getCatalogMaxThinkingLevel($this$effectiveMaxThinkingLevel.getModel()) : maxThinkingLevel;
    }
}
