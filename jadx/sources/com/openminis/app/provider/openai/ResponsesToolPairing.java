package com.openminis.app.provider.openai;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResponsesToolPairing.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/provider/openai/ResponsesToolPairing;", "", "<init>", "()V", "PLACEHOLDER_OUTPUT", "", "sanitize", "Lcom/openminis/app/provider/openai/ResponsesToolPairing$Result;", "items", "Lorg/json/JSONArray;", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponsesToolPairing {
    public static final int $stable = 0;
    public static final ResponsesToolPairing INSTANCE = new ResponsesToolPairing();
    public static final String PLACEHOLDER_OUTPUT = "Tool execution result is unavailable (history was truncated or interrupted).";

    private ResponsesToolPairing() {
    }

    /* JADX INFO: compiled from: ResponsesToolPairing.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/provider/openai/ResponsesToolPairing$Result;", "", "items", "Lorg/json/JSONArray;", "droppedOrphanOutputs", "", "", "droppedDuplicateOutputs", "placeholderCalls", "<init>", "(Lorg/json/JSONArray;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getItems", "()Lorg/json/JSONArray;", "getDroppedOrphanOutputs", "()Ljava/util/List;", "getDroppedDuplicateOutputs", "getPlaceholderCalls", "changed", "", "getChanged", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 8;
        private final List<String> droppedDuplicateOutputs;
        private final List<String> droppedOrphanOutputs;
        private final JSONArray items;
        private final List<String> placeholderCalls;

        public Result(JSONArray items, List<String> droppedOrphanOutputs, List<String> droppedDuplicateOutputs, List<String> placeholderCalls) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(droppedOrphanOutputs, "droppedOrphanOutputs");
            Intrinsics.checkNotNullParameter(droppedDuplicateOutputs, "droppedDuplicateOutputs");
            Intrinsics.checkNotNullParameter(placeholderCalls, "placeholderCalls");
            this.items = items;
            this.droppedOrphanOutputs = droppedOrphanOutputs;
            this.droppedDuplicateOutputs = droppedDuplicateOutputs;
            this.placeholderCalls = placeholderCalls;
        }

        public final JSONArray getItems() {
            return this.items;
        }

        public final List<String> getDroppedOrphanOutputs() {
            return this.droppedOrphanOutputs;
        }

        public final List<String> getDroppedDuplicateOutputs() {
            return this.droppedDuplicateOutputs;
        }

        public final List<String> getPlaceholderCalls() {
            return this.placeholderCalls;
        }

        public final boolean getChanged() {
            return (this.droppedOrphanOutputs.isEmpty() && this.droppedDuplicateOutputs.isEmpty() && this.placeholderCalls.isEmpty()) ? false : true;
        }
    }

    public final Result sanitize(JSONArray items) throws JSONException {
        String str;
        Set duplicated;
        Set orphanOutputs;
        JSONObject item;
        JSONArray items2 = items;
        Intrinsics.checkNotNullParameter(items2, "items");
        HashSet callIds = new HashSet();
        HashMap outputCounts = new HashMap();
        int i = 0;
        int length = items.length();
        while (true) {
            str = "function_call_output";
            if (i >= length) {
                break;
            }
            JSONObject item2 = items2.optJSONObject(i);
            if (item2 != null) {
                String strOptString = item2.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                if (Intrinsics.areEqual(strOptString, "function_call")) {
                    callIds.add(item2.optString("call_id"));
                } else if (Intrinsics.areEqual(strOptString, "function_call_output")) {
                    String id = item2.optString("call_id");
                    HashMap map = outputCounts;
                    Integer num = (Integer) outputCounts.get(id);
                    map.put(id, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
            i++;
        }
        HashSet trailing = new HashSet();
        for (int i2 = items.length() - 1; -1 < i2 && (item = items2.optJSONObject(i2)) != null; i2--) {
            String strOptString2 = item.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            if (!Intrinsics.areEqual(strOptString2, "function_call")) {
                if (!Intrinsics.areEqual(strOptString2, "reasoning")) {
                    break;
                }
            } else {
                trailing.add(item.optString("call_id"));
            }
        }
        Set setKeySet = outputCounts.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Set orphanOutputs2 = SetsKt.minus(setKeySet, (Iterable) callIds);
        HashMap $this$filter$iv = outputCounts;
        Map destination$iv$iv = new LinkedHashMap();
        for (Map.Entry element$iv$iv : $this$filter$iv.entrySet()) {
            String id2 = (String) element$iv$iv.getKey();
            $this$filter$iv = $this$filter$iv;
            int n = ((Number) element$iv$iv.getValue()).intValue();
            if (n > 1 && callIds.contains(id2)) {
                destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
            }
        }
        Set duplicated2 = destination$iv$iv.keySet();
        Set setKeySet2 = outputCounts.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
        Set unanswered = SetsKt.minus(SetsKt.minus((Set) callIds, (Iterable) setKeySet2), (Iterable) trailing);
        if (orphanOutputs2.isEmpty() && duplicated2.isEmpty() && unanswered.isEmpty()) {
            return new Result(items2, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        JSONArray out = new JSONArray();
        HashSet seenOutputs = new HashSet();
        List droppedOrphans = new ArrayList();
        List droppedDuplicates = new ArrayList();
        List placeholders = new ArrayList();
        List pending = new ArrayList();
        int length2 = items.length();
        int i3 = 0;
        while (i3 < length2) {
            int i4 = length2;
            JSONObject item3 = items2.optJSONObject(i3);
            if (item3 == null) {
                duplicated = duplicated2;
                out.put(items2.get(i3));
                orphanOutputs = orphanOutputs2;
            } else {
                duplicated = duplicated2;
                String type = item3.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
                if (!Intrinsics.areEqual(type, str)) {
                    orphanOutputs = orphanOutputs2;
                } else {
                    String id3 = item3.optString("call_id");
                    if (orphanOutputs2.contains(id3)) {
                        orphanOutputs = orphanOutputs2;
                        droppedOrphans.add(id3);
                    } else {
                        orphanOutputs = orphanOutputs2;
                        if (!seenOutputs.add(id3)) {
                            droppedDuplicates.add(id3);
                        }
                    }
                }
                if (!Intrinsics.areEqual(type, "function_call")) {
                    sanitize$flush(pending, out);
                }
                out.put(item3);
                if (Intrinsics.areEqual(type, "function_call")) {
                    String id4 = item3.optString("call_id");
                    if (unanswered.contains(id4)) {
                        placeholders.add(id4);
                        JSONObject $this$sanitize_u24lambda_u241 = new JSONObject();
                        $this$sanitize_u24lambda_u241.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, str);
                        $this$sanitize_u24lambda_u241.put("call_id", id4);
                        $this$sanitize_u24lambda_u241.put("output", "Tool execution result is unavailable (history was truncated or interrupted).");
                        pending.add($this$sanitize_u24lambda_u241);
                    }
                }
            }
            i3++;
            items2 = items;
            length2 = i4;
            duplicated2 = duplicated;
            orphanOutputs2 = orphanOutputs;
            str = str;
        }
        sanitize$flush(pending, out);
        return new Result(out, droppedOrphans, droppedDuplicates, placeholders);
    }

    private static final void sanitize$flush(List<JSONObject> list, JSONArray out) {
        for (JSONObject p : list) {
            out.put(p);
        }
        list.clear();
    }
}
