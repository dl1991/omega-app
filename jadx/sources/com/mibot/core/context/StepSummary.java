package com.mibot.core.context;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.agent.ContextCompressor;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.ScreenFamily;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.ToolTextTail;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StepSummary.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006("}, d2 = {"Lcom/mibot/core/context/StepSummary;", "", "goal", "", "facts", "", "", NotificationCompat.CATEGORY_PROGRESS, "earlier", "", "intent", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)V", "getGoal", "()Ljava/lang/String;", "getFacts", "()Ljava/util/Map;", "getProgress", "()Ljava/util/List;", "getEarlier", "getIntent", HelperHandoff.KEY_NEXT, "line", "results", "Lkotlinx/serialization/json/JsonObject;", "said", "render", "header", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepSummary {

    @Deprecated
    public static final int CLIP = 100;
    private static final Companion Companion = new Companion(null);
    private static final LinkedHashMap<String, String> FACT_KEYS = MapsKt.linkedMapOf(TuplesKt.to(ScreenFamily.APP_PLACE, "apps visited"), TuplesKt.to(ImagesContract.URL, "pages opened"), TuplesKt.to("path", "files read or written"));

    @Deprecated
    public static final int MAX_EARLIER_KINDS = 5;

    @Deprecated
    public static final int MAX_FACT_VALUES = 4;

    @Deprecated
    public static final int MAX_PROGRESS = 15;

    @Deprecated
    public static final String OTHER = "other";
    private final Map<String, Integer> earlier;
    private final Map<String, List<String>> facts;
    private final String goal;
    private final String intent;
    private final List<String> progress;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StepSummary copy$default(StepSummary stepSummary, String str, Map map, List list, Map map2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stepSummary.goal;
        }
        if ((i & 2) != 0) {
            map = stepSummary.facts;
        }
        Map map3 = map;
        if ((i & 4) != 0) {
            list = stepSummary.progress;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            map2 = stepSummary.earlier;
        }
        Map map4 = map2;
        if ((i & 16) != 0) {
            str2 = stepSummary.intent;
        }
        return stepSummary.copy(str, map3, list2, map4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    public final Map<String, List<String>> component2() {
        return this.facts;
    }

    public final List<String> component3() {
        return this.progress;
    }

    public final Map<String, Integer> component4() {
        return this.earlier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    public final StepSummary copy(String goal, Map<String, ? extends List<String>> facts, List<String> progress, Map<String, Integer> earlier, String intent) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(facts, "facts");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(earlier, "earlier");
        return new StepSummary(goal, facts, progress, earlier, intent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepSummary)) {
            return false;
        }
        StepSummary stepSummary = (StepSummary) other;
        return Intrinsics.areEqual(this.goal, stepSummary.goal) && Intrinsics.areEqual(this.facts, stepSummary.facts) && Intrinsics.areEqual(this.progress, stepSummary.progress) && Intrinsics.areEqual(this.earlier, stepSummary.earlier) && Intrinsics.areEqual(this.intent, stepSummary.intent);
    }

    public int hashCode() {
        return (((((((this.goal.hashCode() * 31) + this.facts.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.earlier.hashCode()) * 31) + (this.intent == null ? 0 : this.intent.hashCode());
    }

    public String toString() {
        return "StepSummary(goal=" + this.goal + ", facts=" + this.facts + ", progress=" + this.progress + ", earlier=" + this.earlier + ", intent=" + this.intent + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StepSummary(String goal, Map<String, ? extends List<String>> facts, List<String> progress, Map<String, Integer> earlier, String intent) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(facts, "facts");
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(earlier, "earlier");
        this.goal = goal;
        this.facts = facts;
        this.progress = progress;
        this.earlier = earlier;
        this.intent = intent;
    }

    public /* synthetic */ StepSummary(String str, Map map, List list, Map map2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MapsKt.emptyMap() : map, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? MapsKt.emptyMap() : map2, (i & 16) != 0 ? null : str2);
    }

    public final String getGoal() {
        return this.goal;
    }

    public final Map<String, List<String>> getFacts() {
        return this.facts;
    }

    public final List<String> getProgress() {
        return this.progress;
    }

    public final Map<String, Integer> getEarlier() {
        return this.earlier;
    }

    public final String getIntent() {
        return this.intent;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    public final StepSummary next(String line, List<JsonObject> results, String said) {
        String str;
        String it;
        String contentOrNull;
        String v;
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(results, "results");
        Map f = MapsKt.toMutableMap(this.facts);
        Iterator<JsonObject> it2 = results.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            JsonObject r = it2.next();
            for (Map.Entry<String, String> entry : FACT_KEYS.entrySet()) {
                String key = entry.getKey();
                String kind = entry.getValue();
                Object obj = r.get((Object) key);
                JsonPrimitive it3 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (it3 != null) {
                    if (!it3.getIsString()) {
                        it3 = null;
                    }
                    if (it3 != null && (contentOrNull = JsonElementKt.getContentOrNull(it3)) != null && (v = StringsKt.trim((CharSequence) contentOrNull).toString()) != null) {
                        if (!(v.length() > 0)) {
                            v = null;
                        }
                        if (v != null) {
                            List listEmptyList = (List) f.get(kind);
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            f.put(kind, CollectionsKt.takeLast(CollectionsKt.plus((Collection<? extends String>) CollectionsKt.minus(listEmptyList, Companion.clip(v)), Companion.clip(v)), 4));
                        }
                    }
                }
            }
        }
        List p = CollectionsKt.plus((Collection<? extends String>) this.progress, line);
        List p2 = p;
        Map<String, Integer> mapPlus = this.earlier;
        while (p2.size() > 15) {
            String it4 = StringsKt.trim((CharSequence) StringsKt.substringAfterLast$default((String) CollectionsKt.first(p2), "→ ", (String) null, 2, (Object) null)).toString();
            if (!mapPlus.containsKey(it4) && mapPlus.size() >= 5) {
                it4 = "other";
            }
            Integer num = mapPlus.get(it4);
            mapPlus = MapsKt.plus(mapPlus, TuplesKt.to(it4, Integer.valueOf((num != null ? num.intValue() : 0) + 1)));
            p2 = CollectionsKt.drop(p2, 1);
        }
        String str2 = this.goal;
        if (said == null || (it = Companion.clip(said)) == null) {
            str = this.intent;
        } else {
            String str3 = it.length() > 0 ? it : null;
            if (str3 == null) {
                str = this.intent;
            } else {
                str = str3;
            }
        }
        return new StepSummary(str2, f, p2, mapPlus, str);
    }

    public final String render(String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        StringBuilder $this$render_u24lambda_u249 = new StringBuilder();
        $this$render_u24lambda_u249.append(header).append('\n');
        $this$render_u24lambda_u249.append(ContextCompressor.SUMMARY_REMINDER).append('\n');
        $this$render_u24lambda_u249.append("Goal: " + this.goal).append('\n');
        $this$render_u24lambda_u249.append("Confirmed facts:").append('\n');
        if (this.facts.isEmpty()) {
            $this$render_u24lambda_u249.append("- (none yet)").append('\n');
        }
        Iterable iterableValues = FACT_KEYS.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            String kind = (String) element$iv;
            List<String> list = this.facts.get(kind);
            if (list != null) {
                $this$render_u24lambda_u249.append("- " + kind + ": " + CollectionsKt.joinToString$default(list, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)).append('\n');
            }
        }
        $this$render_u24lambda_u249.append("Progress:").append('\n');
        if (!this.earlier.isEmpty()) {
            $this$render_u24lambda_u249.append("- " + CollectionsKt.sumOfInt(this.earlier.values()) + " earlier steps: " + CollectionsKt.joinToString$default(this.earlier.entrySet(), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.mibot.core.context.StepSummary$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StepSummary.render$lambda$9$lambda$6((Map.Entry) obj);
                }
            }, 30, null)).append('\n');
        }
        Iterable $this$forEach$iv2 = this.progress;
        for (Object element$iv2 : $this$forEach$iv2) {
            $this$render_u24lambda_u249.append("- " + ((String) element$iv2)).append('\n');
        }
        $this$render_u24lambda_u249.append("Next: continue from the most recent steps kept below");
        String it = this.intent;
        if (it != null) {
            $this$render_u24lambda_u249.append(" (last stated plan before folding: " + it + ")");
        }
        return $this$render_u24lambda_u249.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$9$lambda$6(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + StringUtils.SPACE + it.getValue();
    }

    /* JADX INFO: compiled from: StepSummary.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006R-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/context/StepSummary$Companion;", "", "<init>", "()V", "FACT_KEYS", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getFACT_KEYS", "()Ljava/util/LinkedHashMap;", "MAX_FACT_VALUES", "", "MAX_PROGRESS", "MAX_EARLIER_KINDS", "OTHER", "CLIP", "clip", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LinkedHashMap<String, String> getFACT_KEYS() {
            return StepSummary.FACT_KEYS;
        }

        public final String clip(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            String one = StringsKt.trim((CharSequence) StringsKt.replace$default(s, '\n', ' ', false, 4, (Object) null)).toString();
            if (one.length() <= 100) {
                return one;
            }
            return StringsKt.take(one, 100) + ToolTextTail.ELLIPSIS;
        }
    }
}
