package com.mibot.core.agent;

import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextRecovery.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J,\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002J \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/ContextRecovery;", "", "<init>", "()V", "ensure", "", "Lcom/mibot/core/model/Message;", "full", "compressed", "origins", "", "ids", "", "m", "userKey", "ruleKey", "Lkotlin/Pair;", "Lcom/mibot/core/agent/ContextKind;", "message", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextRecovery {
    public static final ContextRecovery INSTANCE = new ContextRecovery();

    private ContextRecovery() {
    }

    public final List<Message> ensure(List<Message> full, List<Message> compressed) {
        boolean z;
        Intrinsics.checkNotNullParameter(full, "full");
        Intrinsics.checkNotNullParameter(compressed, "compressed");
        List<Message> $this$filter$iv = compressed;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((Message) element$iv$iv).getAuthor() == Author.User) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final Iterable $this$groupingBy$iv = (List) destination$iv$iv;
        Map userCounts = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<Message, Message>() { // from class: com.mibot.core.agent.ContextRecovery$ensure$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<Message> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public Message keyOf(Message element) {
                Message p0 = element;
                return this.userKey(p0);
            }
        }));
        List<Message> $this$mapNotNull$iv = compressed;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Message p0 = (Message) element$iv$iv$iv;
            Pair<ContextKind, String> pairRuleKey = ruleKey(p0);
            if (pairRuleKey != null) {
                destination$iv$iv2.add(pairRuleKey);
            }
        }
        final Iterable $this$groupingBy$iv2 = (List) destination$iv$iv2;
        Map ruleCounts = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<Pair<? extends ContextKind, ? extends String>, Pair<? extends ContextKind, ? extends String>>() { // from class: com.mibot.core.agent.ContextRecovery$ensure$$inlined$groupingBy$2
            @Override // kotlin.collections.Grouping
            public Iterator<Pair<? extends ContextKind, ? extends String>> sourceIterator() {
                return $this$groupingBy$iv2.iterator();
            }

            @Override // kotlin.collections.Grouping
            public Pair<? extends ContextKind, ? extends String> keyOf(Pair<? extends ContextKind, ? extends String> element) {
                return element;
            }
        }));
        Iterable $this$filter$iv2 = CollectionsKt.getIndices(full);
        Collection destination$iv$iv3 = new ArrayList();
        for (Integer num : $this$filter$iv2) {
            Message m = full.get(num.intValue());
            if (m.getAuthor() == Author.User) {
                z = !ensure$take(userCounts, INSTANCE.userKey(m));
            } else {
                Pair<ContextKind, String> pairRuleKey2 = INSTANCE.ruleKey(m);
                if (pairRuleKey2 != null) {
                    z = !ensure$take(ruleCounts, pairRuleKey2);
                }
            }
            if (z) {
                destination$iv$iv3.add(num);
            }
        }
        List missing = (List) destination$iv$iv3;
        if (missing.isEmpty()) {
            return compressed;
        }
        List<Integer> listOrigins = origins(full, compressed);
        List<Message> mutableList = CollectionsKt.toMutableList((Collection) compressed);
        List at = CollectionsKt.toMutableList((Collection) listOrigins);
        Iterator it = missing.iterator();
        while (it.hasNext()) {
            int i = ((Number) it.next()).intValue();
            int index$iv = 0;
            Iterator it2 = at.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    index$iv = -1;
                    break;
                }
                Object item$iv = it2.next();
                Integer it3 = (Integer) item$iv;
                if (it3 != null && it3.intValue() > i) {
                    break;
                }
                index$iv++;
            }
            int it4 = Integer.valueOf(index$iv).intValue();
            if (it4 < 0) {
                it4 = mutableList.size();
            }
            while (it4 < mutableList.size() && mutableList.get(it4).getRole() == Role.Tool) {
                it4++;
            }
            mutableList.add(it4, ContextBuilder.INSTANCE.withoutRuntimeState(full.get(i)));
            at.add(it4, Integer.valueOf(i));
        }
        return mutableList;
    }

    private static final <K> boolean ensure$take(Map<K, Integer> map, K k) {
        Integer num = map.get(k);
        int left = num != null ? num.intValue() : 0;
        if (left > 0) {
            map.put(k, Integer.valueOf(left - 1));
        }
        return left > 0;
    }

    private final List<Integer> origins(List<Message> full, List<Message> compressed) {
        Integer num;
        Integer num2;
        Object answer$iv;
        HashMap byId = new HashMap();
        HashMap byKey = new HashMap();
        List<Message> $this$forEachIndexed$iv = full;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Message m = (Message) item$iv;
            Iterable $this$forEach$iv = INSTANCE.ids(m);
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                byId.putIfAbsent(it, Integer.valueOf(i));
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            }
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            HashMap $this$getOrPut$iv = byKey;
            Message messageUserKey = INSTANCE.userKey(m);
            Object value$iv = $this$getOrPut$iv.get(messageUserKey);
            if (value$iv == null) {
                answer$iv = new ArrayDeque();
                $this$getOrPut$iv.put(messageUserKey, answer$iv);
            } else {
                answer$iv = value$iv;
            }
            ((ArrayDeque) answer$iv).addLast(Integer.valueOf(i));
            i = index$iv;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
        }
        List<Message> $this$map$iv = compressed;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Message m2 = (Message) item$iv$iv;
            Iterator<T> it2 = INSTANCE.ids(m2).iterator();
            do {
                num = null;
                if (!it2.hasNext()) {
                    num2 = null;
                    break;
                }
                String p0 = (String) it2.next();
                num2 = (Integer) byId.get(p0);
            } while (num2 == null);
            if (num2 == null) {
                ArrayDeque arrayDeque = (ArrayDeque) byKey.get(INSTANCE.userKey(m2));
                if (arrayDeque != null) {
                    num = (Integer) arrayDeque.removeFirstOrNull();
                }
            } else {
                num = num2;
            }
            destination$iv$iv.add(num);
        }
        return (List) destination$iv$iv;
    }

    private final List<String> ids(Message m) {
        Iterable $this$mapNotNull$iv = m.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Part it = (Part) element$iv$iv$iv;
            String id = it instanceof Part.ToolCall ? ((Part.ToolCall) it).getId() : it instanceof Part.ToolResult ? ((Part.ToolResult) it).getCallId() : null;
            if (id != null) {
                destination$iv$iv.add(id);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Message userKey(Message m) {
        return ContextBuilder.INSTANCE.withoutRuntimeState(m);
    }

    private final Pair<ContextKind, String> ruleKey(Message message) {
        ContextKind it = ContextBuilder.INSTANCE.kindOf(message);
        if (it == null) {
            return null;
        }
        if (!it.getPinned()) {
            it = null;
        }
        if (it != null) {
            return TuplesKt.to(it, ContextBuilder.INSTANCE.sourceOf(message));
        }
        return null;
    }
}
