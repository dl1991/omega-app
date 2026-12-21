package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.knowledge.GuideCatalogKt;
import com.mibot.core.knowledge.GuideInfo;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: GuideRecommender.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u001a\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/GuideRecommender;", "", "<init>", "()V", "id", "", "info", "Lcom/mibot/core/knowledge/GuideInfo;", "line", "index", "catalog", "Lcom/mibot/core/knowledge/GuideCatalog;", MainScreenWatch.KEY_TASK, "viewedPersonal", "verb", "Lcom/mibot/core/tool/Verb;", "content", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GuideRecommender {
    public static final GuideRecommender INSTANCE = new GuideRecommender();

    private GuideRecommender() {
    }

    public final String id(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return info.getKind() + ":" + info.getName();
    }

    public final String line(GuideInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return "- " + id(info) + "(" + info.getDisplay() + "):" + info.getDescription();
    }

    public final String index(GuideCatalog catalog, String task) {
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(task, "task");
        Iterable $this$filter$iv = GuideCatalog.find$default(catalog, task, null, 3, 60, null, 18, null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (GuideCatalogKt.getKNOWLEDGE_KINDS().contains(((GuideInfo) element$iv$iv).getKind())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List knowledge = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = catalog.getItems();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (GuideCatalogKt.getSKILL_KINDS().contains(((GuideInfo) element$iv$iv2).getKind())) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        List skills = CollectionsKt.sortedWith((List) destination$iv$iv2, ComparisonsKt.compareBy(new Function1() { // from class: com.mibot.core.agent.GuideRecommender$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideRecommender.index$lambda$2((GuideInfo) obj);
            }
        }, new Function1() { // from class: com.mibot.core.agent.GuideRecommender$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GuideRecommender.index$lambda$3((GuideInfo) obj);
            }
        }));
        Iterable $this$filter$iv3 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(GuideRecommenderKt.KNOWLEDGE_INDEX_HEADER, knowledge), TuplesKt.to(GuideRecommenderKt.SKILL_INDEX_HEADER, skills)});
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv3) {
            if (!((Collection) ((Pair) element$iv$iv3).getSecond()).isEmpty()) {
                destination$iv$iv3.add(element$iv$iv3);
            }
        }
        List it = (List) destination$iv$iv3;
        if (it.isEmpty()) {
            it = null;
        }
        if (it != null) {
            return CollectionsKt.joinToString$default(it, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.GuideRecommender$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GuideRecommender.index$lambda$6((Pair) obj);
                }
            }, 30, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable index$lambda$2(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!Intrinsics.areEqual(it.getKind(), KnowledgeIndex.SKILL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable index$lambda$3(GuideInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence index$lambda$6(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String header = (String) pair.component1();
        List items = (List) pair.component2();
        return header + StringUtils.LF + CollectionsKt.joinToString$default(items, StringUtils.LF, null, null, 0, null, new GuideRecommender$index$3$1(INSTANCE), 30, null);
    }

    public final String viewedPersonal(Verb verb, JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (verb != Verb.SkillRead || !Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return null;
        }
        Object obj = content.get("kind");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, GuideCatalogKt.PERSONAL_KIND)) {
            return null;
        }
        Object obj2 = content.get(HintConstants.AUTOFILL_HINT_NAME);
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive2 != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive2);
        }
        return null;
    }
}
