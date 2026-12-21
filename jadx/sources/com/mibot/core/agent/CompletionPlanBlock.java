package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: TaskProgress.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u000e*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/agent/CompletionPlanBlock;", "", "<init>", "()V", "OPEN", "", "BLOCK", "Lkotlin/text/Regex;", "ROOT_KEYS", "", "METRIC_KEYS", "visible", "text", "incompleteStart", "", "extract", "Lcom/mibot/core/agent/CompletionPlanBlock$Extracted;", "parse", "Lcom/mibot/core/agent/CompletionUpdate;", ChatSearchUnits.BODY, "string", "Lkotlinx/serialization/json/JsonObject;", "key", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "MAX_BLOCK", "MAX_CRITERIA", "MAX_CRITERION", "Extracted", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompletionPlanBlock {
    private static final int MAX_BLOCK = 8000;
    private static final int MAX_CRITERIA = 12;
    private static final int MAX_CRITERION = 300;
    private static final String OPEN = "<task_progress>";
    public static final CompletionPlanBlock INSTANCE = new CompletionPlanBlock();
    private static final Regex BLOCK = new Regex("<task_progress>(.*?)</task_progress>", RegexOption.DOT_MATCHES_ALL);
    private static final Set<String> ROOT_KEYS = SetsKt.setOf((Object[]) new String[]{"criteria", "metric", "complete"});
    private static final Set<String> METRIC_KEYS = SetsKt.setOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_NAME, "done", "total", "boundary"});

    private CompletionPlanBlock() {
    }

    /* JADX INFO: compiled from: TaskProgress.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/mibot/core/agent/CompletionPlanBlock$Extracted;", "", "text", "", "updates", "", "Lcom/mibot/core/agent/CompletionUpdate;", "errors", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getUpdates", "()Ljava/util/List;", "getErrors", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Extracted {
        private final List<String> errors;
        private final String text;
        private final List<CompletionUpdate> updates;

        public Extracted(String text, List<CompletionUpdate> updates, List<String> errors) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(updates, "updates");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.text = text;
            this.updates = updates;
            this.errors = errors;
        }

        public final List<String> getErrors() {
            return this.errors;
        }

        public final String getText() {
            return this.text;
        }

        public final List<CompletionUpdate> getUpdates() {
            return this.updates;
        }
    }

    public final String visible(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String complete = BLOCK.replace(text, "");
        int incomplete = incompleteStart(complete);
        if (incomplete < 0) {
            return complete;
        }
        String strSubstring = complete.substring(0, incomplete);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final int incompleteStart(String text) {
        int open = StringsKt.indexOf$default((CharSequence) text, OPEN, 0, false, 6, (Object) null);
        if (open >= 0) {
            return open;
        }
        int last = StringsKt.lastIndexOf$default((CharSequence) text, Typography.less, 0, false, 6, (Object) null);
        if (last < 0) {
            return -1;
        }
        String suffix = text.substring(last);
        Intrinsics.checkNotNullExpressionValue(suffix, "substring(...)");
        if (suffix.length() < 2 || !StringsKt.startsWith$default(OPEN, suffix, false, 2, (Object) null)) {
            return -1;
        }
        return last;
    }

    public final Extracted extract(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List updates = new ArrayList();
        List errors = new ArrayList();
        Sequence $this$forEach$iv = Regex.findAll$default(BLOCK, text, 0, 2, null);
        for (Object element$iv : $this$forEach$iv) {
            MatchResult match = (MatchResult) element$iv;
            String body = StringsKt.trim((CharSequence) match.getGroupValues().get(1)).toString();
            if (body.length() > 8000) {
                errors.add("task_progress block is too long");
            } else {
                try {
                    updates.add(INSTANCE.parse(body));
                } catch (Exception e) {
                    List list = errors;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "invalid task_progress block";
                    }
                    list.add(message);
                }
            }
        }
        if (incompleteStart(BLOCK.replace(text, "")) >= 0) {
            errors.add("unclosed task_progress block");
        }
        return new Extracted(StringsKt.trim((CharSequence) visible(text)).toString(), updates, errors);
    }

    private final CompletionUpdate parse(String body) {
        boolean z;
        List list;
        MetricUpdate change;
        boolean z2;
        String content;
        String text;
        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(body);
        JsonObject root = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        if (root == null) {
            throw new IllegalArgumentException("task_progress must be a JSON object");
        }
        Iterable $this$all$iv = root.keySet();
        boolean z3 = true;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it = $this$all$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (!ROOT_KEYS.contains(it2)) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException("unknown task_progress field".toString());
        }
        JsonElement value = (JsonElement) root.get((Object) "criteria");
        if (value != null) {
            JsonArray items = value instanceof JsonArray ? (JsonArray) value : null;
            if (items == null) {
                throw new IllegalArgumentException("criteria must be an array");
            }
            int size = items.size();
            if (!(1 <= size && size < 13)) {
                throw new IllegalArgumentException("criteria must contain 1..12 items".toString());
            }
            Iterable $this$map$iv = items;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                JsonElement item = (JsonElement) item$iv$iv;
                JsonPrimitive jsonPrimitive = item instanceof JsonPrimitive ? (JsonPrimitive) item : null;
                if (jsonPrimitive != null) {
                    JsonPrimitive it3 = jsonPrimitive;
                    if (!it3.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null && (text = StringsKt.trim((CharSequence) content).toString()) != null) {
                        if (!((text.length() > 0 ? z3 : false) && text.length() <= 300)) {
                            throw new IllegalArgumentException("criterion is empty or too long".toString());
                        }
                        destination$iv$iv.add(text);
                        z3 = true;
                    }
                }
                throw new IllegalArgumentException("criterion must be a string");
            }
            list = (List) destination$iv$iv;
        } else {
            list = null;
        }
        List criteria = list;
        JsonElement value2 = (JsonElement) root.get((Object) "metric");
        if (value2 != null) {
            JsonObject obj = value2 instanceof JsonObject ? (JsonObject) value2 : null;
            if (obj == null) {
                throw new IllegalArgumentException("metric must be an object");
            }
            Iterable $this$all$iv2 = obj.keySet();
            if (!($this$all$iv2 instanceof Collection) || !((Collection) $this$all$iv2).isEmpty()) {
                Iterator it4 = $this$all$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z2 = true;
                        break;
                    }
                    Object element$iv2 = it4.next();
                    String it5 = (String) element$iv2;
                    if (!METRIC_KEYS.contains(it5)) {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalArgumentException("unknown metric field".toString());
            }
            if (obj.isEmpty()) {
                throw new IllegalArgumentException("metric must not be empty".toString());
            }
            String it6 = INSTANCE.string(obj, HintConstants.AUTOFILL_HINT_NAME);
            if (it6 == null) {
                it6 = null;
            } else if (!(!StringsKt.isBlank(it6) && it6.length() <= 80)) {
                throw new IllegalArgumentException("invalid metric.name".toString());
            }
            Integer numM8657int = INSTANCE.m8657int(obj, "done");
            if (numM8657int != null) {
                int it7 = numM8657int.intValue();
                if (!(it7 >= 0)) {
                    throw new IllegalArgumentException("metric.done must be non-negative".toString());
                }
            } else {
                numM8657int = null;
            }
            Integer numM8657int2 = INSTANCE.m8657int(obj, "total");
            if (numM8657int2 != null) {
                int it8 = numM8657int2.intValue();
                if (!(it8 > 0)) {
                    throw new IllegalArgumentException("metric.total must be positive".toString());
                }
                Unit unit = Unit.INSTANCE;
            } else {
                numM8657int2 = null;
            }
            String it9 = INSTANCE.string(obj, "boundary");
            if (it9 != null) {
                if (!(it9.length() <= 200)) {
                    throw new IllegalArgumentException("metric.boundary is too long".toString());
                }
                Unit unit2 = Unit.INSTANCE;
            } else {
                it9 = null;
            }
            change = new MetricUpdate(it6, numM8657int, numM8657int2, it9);
            if (change.getDone() != null && change.getTotal() != null) {
                if (!(change.getDone().intValue() <= change.getTotal().intValue())) {
                    throw new IllegalArgumentException("metric.done exceeds total".toString());
                }
            }
        } else {
            change = null;
        }
        MetricUpdate metric = change;
        Object obj2 = root.get((Object) "complete");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        Boolean complete = jsonPrimitive2 != null ? JsonElementKt.getBooleanOrNull(jsonPrimitive2) : null;
        if (root.containsKey((Object) "complete")) {
            if (!(complete != null)) {
                throw new IllegalArgumentException("complete must be boolean".toString());
            }
        }
        if ((criteria == null && metric == null && complete == null) ? false : true) {
            return new CompletionUpdate(criteria, metric, complete);
        }
        throw new IllegalArgumentException("empty task_progress update".toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        if (r1 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String string(JsonObject jsonObject, String str) {
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
        String content = null;
        if (jsonElement != null) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                JsonPrimitive jsonPrimitive2 = jsonPrimitive.getIsString() ? jsonPrimitive : null;
                if (jsonPrimitive2 != null) {
                    content = jsonPrimitive2.getContent();
                }
            }
            throw new IllegalArgumentException(str + " must be a string");
        }
        return content;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m8657int(JsonObject $this$int, String key) {
        Integer intOrNull;
        JsonElement it = (JsonElement) $this$int.get((Object) key);
        if (it == null) {
            return null;
        }
        JsonPrimitive jsonPrimitive = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
            throw new IllegalArgumentException(key + " must be an integer");
        }
        return Integer.valueOf(intOrNull.intValue());
    }
}
