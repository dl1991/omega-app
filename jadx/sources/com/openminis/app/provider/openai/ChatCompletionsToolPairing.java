package com.openminis.app.provider.openai;

import androidx.core.app.NotificationCompat;
import com.mibot.core.uistate.InterfacesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatCompletionsToolPairing.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/provider/openai/ChatCompletionsToolPairing;", "", "<init>", "()V", "PLACEHOLDER_REPLY", "", "HISTORY_REPAIR_REPLY", "SYNTHETIC_REPLIES", "", "getSYNTHETIC_REPLIES", "()Ljava/util/Set;", "sanitize", "Lcom/openminis/app/provider/openai/ChatCompletionsToolPairing$Result;", "messages", "Lorg/json/JSONArray;", "toolCallIds", "", NotificationCompat.CATEGORY_MESSAGE, "Lorg/json/JSONObject;", "adjacentReplyRange", "Lkotlin/ranges/IntRange;", "index", "", "isWellFormed", "", "Result", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatCompletionsToolPairing {
    public static final String PLACEHOLDER_REPLY = "Tool execution result is unavailable (history was truncated or interrupted).";
    public static final ChatCompletionsToolPairing INSTANCE = new ChatCompletionsToolPairing();
    public static final String HISTORY_REPAIR_REPLY = "Tool execution was interrupted by an unexpected error.";
    private static final Set<String> SYNTHETIC_REPLIES = SetsKt.setOf((Object[]) new String[]{"Tool execution result is unavailable (history was truncated or interrupted).", HISTORY_REPAIR_REPLY});
    public static final int $stable = 8;

    private ChatCompletionsToolPairing() {
    }

    public final Set<String> getSYNTHETIC_REPLIES() {
        return SYNTHETIC_REPLIES;
    }

    /* JADX INFO: compiled from: ChatCompletionsToolPairing.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/provider/openai/ChatCompletionsToolPairing$Result;", "", "messages", "Lorg/json/JSONArray;", "movedReplies", "", "", "droppedDuplicateReplies", "droppedOrphanReplies", "placeholderCalls", "<init>", "(Lorg/json/JSONArray;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMessages", "()Lorg/json/JSONArray;", "getMovedReplies", "()Ljava/util/List;", "getDroppedDuplicateReplies", "getDroppedOrphanReplies", "getPlaceholderCalls", "changed", "", "getChanged", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        public static final int $stable = 8;
        private final List<String> droppedDuplicateReplies;
        private final List<String> droppedOrphanReplies;
        private final JSONArray messages;
        private final List<String> movedReplies;
        private final List<String> placeholderCalls;

        public Result(JSONArray messages, List<String> movedReplies, List<String> droppedDuplicateReplies, List<String> droppedOrphanReplies, List<String> placeholderCalls) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(movedReplies, "movedReplies");
            Intrinsics.checkNotNullParameter(droppedDuplicateReplies, "droppedDuplicateReplies");
            Intrinsics.checkNotNullParameter(droppedOrphanReplies, "droppedOrphanReplies");
            Intrinsics.checkNotNullParameter(placeholderCalls, "placeholderCalls");
            this.messages = messages;
            this.movedReplies = movedReplies;
            this.droppedDuplicateReplies = droppedDuplicateReplies;
            this.droppedOrphanReplies = droppedOrphanReplies;
            this.placeholderCalls = placeholderCalls;
        }

        public final JSONArray getMessages() {
            return this.messages;
        }

        public final List<String> getMovedReplies() {
            return this.movedReplies;
        }

        public final List<String> getDroppedDuplicateReplies() {
            return this.droppedDuplicateReplies;
        }

        public final List<String> getDroppedOrphanReplies() {
            return this.droppedOrphanReplies;
        }

        public final List<String> getPlaceholderCalls() {
            return this.placeholderCalls;
        }

        public final boolean getChanged() {
            return (this.movedReplies.isEmpty() && this.droppedDuplicateReplies.isEmpty() && this.droppedOrphanReplies.isEmpty() && this.placeholderCalls.isEmpty()) ? false : true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0148 A[SYNTHETIC] */
    public final Result sanitize(JSONArray messages) throws JSONException {
        String str;
        String str2;
        int i;
        Pair pick;
        int first;
        int iIntValue;
        boolean z;
        Object element$iv;
        Object answer$iv;
        JSONArray messages2 = messages;
        Intrinsics.checkNotNullParameter(messages2, "messages");
        if (isWellFormed(messages)) {
            return new Result(messages, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        LinkedHashMap replies = new LinkedHashMap();
        int i2 = 0;
        int length = messages.length();
        while (true) {
            str = "tool_call_id";
            if (i2 >= length) {
                break;
            }
            JSONObject msg = messages2.optJSONObject(i2);
            if (msg != null && Intrinsics.areEqual(msg.optString(InterfacesKt.DESCRIBED_ROLE), "tool")) {
                LinkedHashMap $this$getOrPut$iv = replies;
                String strOptString = msg.optString("tool_call_id");
                Object value$iv = $this$getOrPut$iv.get(strOptString);
                if (value$iv == null) {
                    answer$iv = new ArrayList();
                    $this$getOrPut$iv.put(strOptString, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                ((ArrayList) answer$iv).add(TuplesKt.to(Integer.valueOf(i2), msg));
            }
            i2++;
        }
        JSONArray out = new JSONArray();
        List moved = new ArrayList();
        List placeholders = new ArrayList();
        HashSet claimedIds = new HashSet();
        int i3 = 0;
        int length2 = messages.length();
        while (i3 < length2) {
            JSONObject msg2 = messages2.optJSONObject(i3);
            if (msg2 == null) {
                out.put(messages2.get(i3));
                str2 = str;
                i = length2;
            } else if (Intrinsics.areEqual(msg2.optString(InterfacesKt.DESCRIBED_ROLE), "tool")) {
                str2 = str;
                i = length2;
            } else {
                out.put(msg2);
                List<String> list = toolCallIds(msg2);
                if (list == null) {
                    str2 = str;
                    i = length2;
                } else {
                    IntRange adjacent = adjacentReplyRange(messages2, i3);
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        String id = it.next();
                        claimedIds.add(id);
                        ArrayList candidates = (ArrayList) replies.get(id);
                        length2 = length2;
                        Pair pair = null;
                        if (candidates != null) {
                            ArrayList $this$firstOrNull$iv = candidates;
                            Iterator it2 = $this$firstOrNull$iv.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    msg2 = msg2;
                                    list = list;
                                    element$iv = null;
                                    break;
                                }
                                element$iv = it2.next();
                                Pair it3 = (Pair) element$iv;
                                msg2 = msg2;
                                list = list;
                                if (!SYNTHETIC_REPLIES.contains(((JSONObject) it3.getSecond()).optString("content"))) {
                                    break;
                                }
                                msg2 = msg2;
                                list = list;
                            }
                            Pair pair2 = (Pair) element$iv;
                            if (pair2 != null) {
                                pair = pair2;
                            }
                            pick = pair;
                            if (pick == null) {
                                placeholders.add(id);
                                JSONObject $this$sanitize_u24lambda_u242 = new JSONObject();
                                $this$sanitize_u24lambda_u242.put(InterfacesKt.DESCRIBED_ROLE, "tool");
                                $this$sanitize_u24lambda_u242.put(str, id);
                                $this$sanitize_u24lambda_u242.put("content", "Tool execution result is unavailable (history was truncated or interrupted).");
                                out.put($this$sanitize_u24lambda_u242);
                                str = str;
                                it = it;
                            } else {
                                String str3 = str;
                                Iterator<String> it4 = it;
                                Intrinsics.checkNotNull(candidates);
                                candidates.remove(pick);
                                first = adjacent.getFirst();
                                int last = adjacent.getLast();
                                iIntValue = ((Number) pick.getFirst()).intValue();
                                z = false;
                                if (first <= iIntValue && iIntValue <= last) {
                                    z = true;
                                }
                                if (!z) {
                                    moved.add(id);
                                }
                                out.put(pick.getSecond());
                                str = str3;
                                it = it4;
                            }
                        } else {
                            msg2 = msg2;
                            list = list;
                        }
                        if (candidates != null) {
                            pair = (Pair) CollectionsKt.firstOrNull((List) candidates);
                        }
                        pick = pair;
                        if (pick == null) {
                            placeholders.add(id);
                            JSONObject $this$sanitize_u24lambda_u243 = new JSONObject();
                            $this$sanitize_u24lambda_u243.put(InterfacesKt.DESCRIBED_ROLE, "tool");
                            $this$sanitize_u24lambda_u243.put(str, id);
                            $this$sanitize_u24lambda_u243.put("content", "Tool execution result is unavailable (history was truncated or interrupted).");
                            out.put($this$sanitize_u24lambda_u243);
                            str = str;
                            it = it;
                        } else {
                            String str4 = str;
                            Iterator<String> it5 = it;
                            Intrinsics.checkNotNull(candidates);
                            candidates.remove(pick);
                            first = adjacent.getFirst();
                            int last2 = adjacent.getLast();
                            iIntValue = ((Number) pick.getFirst()).intValue();
                            z = false;
                            if (first <= iIntValue) {
                                z = true;
                            }
                            if (!z) {
                                moved.add(id);
                            }
                            out.put(pick.getSecond());
                            str = str4;
                            it = it5;
                        }
                    }
                    str2 = str;
                    i = length2;
                }
            }
            i3++;
            messages2 = messages;
            length2 = i;
            str = str2;
        }
        List duplicates = new ArrayList();
        List orphans = new ArrayList();
        for (Map.Entry entry : replies.entrySet()) {
            String id2 = (String) entry.getKey();
            ArrayList left = (ArrayList) entry.getValue();
            Iterator it6 = left.iterator();
            Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
            while (it6.hasNext()) {
                Object next = it6.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                (claimedIds.contains(id2) ? duplicates : orphans).add(id2);
            }
        }
        return new Result(out, moved, duplicates, orphans, placeholders);
    }

    private final List<String> toolCallIds(JSONObject msg) {
        JSONArray calls;
        String strOptString;
        if (!Intrinsics.areEqual(msg.optString(InterfacesKt.DESCRIBED_ROLE), "assistant") || (calls = msg.optJSONArray("tool_calls")) == null || calls.length() == 0) {
            return null;
        }
        Iterable $this$map$iv = RangesKt.until(0, calls.length());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            JSONObject jSONObjectOptJSONObject = calls.optJSONObject(item$iv$iv);
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("id")) == null) {
                strOptString = "";
            }
            destination$iv$iv.add(strOptString);
        }
        return (List) destination$iv$iv;
    }

    private final IntRange adjacentReplyRange(JSONArray messages, int index) {
        int end = index;
        while (end + 1 < messages.length()) {
            JSONObject jSONObjectOptJSONObject = messages.optJSONObject(end + 1);
            if (!Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(InterfacesKt.DESCRIBED_ROLE) : null, "tool")) {
                break;
            }
            end++;
        }
        return new IntRange(index + 1, end);
    }

    private final boolean isWellFormed(JSONArray messages) {
        String strOptString;
        int i = 0;
        while (i < messages.length()) {
            JSONObject msg = messages.optJSONObject(i);
            if (msg == null) {
                i++;
            } else {
                if (Intrinsics.areEqual(msg.optString(InterfacesKt.DESCRIBED_ROLE), "tool")) {
                    return false;
                }
                List<String> list = toolCallIds(msg);
                if (list == null) {
                    i++;
                } else {
                    IntRange run = adjacentReplyRange(messages, i);
                    IntRange $this$map$iv = run;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    Iterator<Integer> it = $this$map$iv.iterator();
                    while (it.hasNext()) {
                        int item$iv$iv = ((IntIterator) it).nextInt();
                        JSONObject jSONObjectOptJSONObject = messages.optJSONObject(item$iv$iv);
                        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("tool_call_id")) == null) {
                            strOptString = "";
                        }
                        destination$iv$iv.add(strOptString);
                    }
                    List replyIds = (List) destination$iv$iv;
                    if (replyIds.size() != list.size() || !Intrinsics.areEqual(CollectionsKt.sorted(replyIds), CollectionsKt.sorted(list))) {
                        return false;
                    }
                    i = run.getLast() + 1;
                }
            }
        }
        return true;
    }
}
