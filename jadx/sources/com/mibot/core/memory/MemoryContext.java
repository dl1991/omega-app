package com.mibot.core.memory;

import com.mibot.core.agent.TokenEstimate;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019J,\u0010\u001a\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0017H\u0002J,\u0010\u001c\u001a\u0004\u0018\u00010\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0017H\u0002J8\u0010\u001d\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u0005H\u0002J<\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00120\u001e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mibot/core/memory/MemoryContext;", "", "<init>", "()V", "MAX_TOKENS", "", "FULL_MAX_TOKENS", "MAX_PINNED", "MAX_RELEVANT", "MAX_PROCEDURES", "MIN_SCORE", "", "FACTS_HEADER", "", "PROCEDURES_HEADER", "build", "Lcom/mibot/core/memory/MemoryBlock;", "items", "", "Lcom/mibot/core/memory/MemoryItem;", "goal", "lastUserTurn", "rewrite", "Lkotlin/Function1;", "mode", "Lcom/mibot/core/memory/MemoryContext$Mode;", "full", "active", "fullIfFits", "ordered", "Lkotlin/Pair;", "maxProcedures", "render", "Mode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryContext {
    private static final String FACTS_HEADER = "Memories about the user (things the user told you; may be out of date; when they conflict with what the user says now, follow what they say now):";
    public static final int FULL_MAX_TOKENS = 4000;
    public static final MemoryContext INSTANCE = new MemoryContext();
    public static final int MAX_PINNED = 5;
    public static final int MAX_PROCEDURES = 3;
    public static final int MAX_RELEVANT = 8;
    public static final int MAX_TOKENS = 800;
    public static final double MIN_SCORE = 0.5d;
    private static final String PROCEDURES_HEADER = "Ways of doing things the user approved (when they conflict with what the user says now, follow what they say now):";

    private MemoryContext() {
    }

    /* JADX INFO: compiled from: MemoryContext.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/memory/MemoryContext$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Relevant", "Full", "Auto", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        Relevant,
        Full,
        Auto;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemoryBlock build$default(MemoryContext memoryContext, List list, String str, String str2, Function1 function1, Mode mode, int i, Object obj) {
        Function1 function2;
        Mode mode2;
        if ((i & 8) == 0) {
            function2 = function1;
        } else {
            function2 = new Function1() { // from class: com.mibot.core.memory.MemoryContext$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MemoryContext.build$lambda$0((String) obj2);
                }
            };
        }
        if ((i & 16) == 0) {
            mode2 = mode;
        } else {
            mode2 = Mode.Relevant;
        }
        return memoryContext.build(list, str, str2, function2, mode2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String build$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public final MemoryBlock build(List<MemoryItem> items, String goal, String lastUserTurn, Function1<? super String, String> rewrite, Mode mode) {
        MemoryBlock it;
        MemoryBlock it2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(rewrite, "rewrite");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<MemoryItem> $this$filter$iv = items;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((MemoryItem) element$iv$iv).getStatus() == MemoryStatus.active) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List active = (List) destination$iv$iv;
        if (active.isEmpty()) {
            return new MemoryBlock(null, CollectionsKt.emptyList());
        }
        if (mode == Mode.Full && (it2 = full(active, rewrite)) != null) {
            return it2;
        }
        if (mode != Mode.Auto || (it = fullIfFits(active, rewrite)) == null) {
            String query = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{goal, lastUserTurn}), StringUtils.LF, null, null, 0, null, null, 62, null);
            List<Pair> ranked = MemoryIndex.search$default(new MemoryIndex(active), query, active.size(), false, 4, null);
            List<Pair> $this$associate$iv = ranked;
            int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
            final Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            for (Pair it3 : $this$associate$iv) {
                Pair pair = TuplesKt.to(((MemoryItem) it3.getFirst()).getId(), it3.getSecond());
                destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
            }
            Ref.IntRef procedures = new Ref.IntRef();
            List pinned = new ArrayList();
            List $this$filter$iv2 = active;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv2) {
                if (((MemoryItem) element$iv$iv2).getPinned()) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            }
            final Comparator comparator = new Comparator() { // from class: com.mibot.core.memory.MemoryContext$build$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    MemoryItem it4 = (MemoryItem) t2;
                    Double d = (Double) destination$iv$iv2.get(it4.getId());
                    Double dValueOf = Double.valueOf(0.0d);
                    Double d2 = d != null ? d : dValueOf;
                    MemoryItem it5 = (MemoryItem) t;
                    Double d3 = (Double) destination$iv$iv2.get(it5.getId());
                    return ComparisonsKt.compareValues(d2, d3 != null ? d3 : dValueOf);
                }
            };
            for (MemoryItem m : CollectionsKt.sortedWith((List) destination$iv$iv3, new Comparator() { // from class: com.mibot.core.memory.MemoryContext$build$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    MemoryItem it4 = (MemoryItem) t2;
                    Long lValueOf = Long.valueOf(it4.getUpdatedAt());
                    MemoryItem it5 = (MemoryItem) t;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it5.getUpdatedAt()));
                }
            })) {
                if (pinned.size() == 5) {
                    break;
                }
                if (build$procedureFits(procedures, m)) {
                    if (m.getKind() == MemoryKind.procedure) {
                        procedures.element++;
                    }
                    pinned.add(m);
                }
            }
            List relevant = new ArrayList();
            for (Pair pair2 : ranked) {
                MemoryItem item = (MemoryItem) pair2.component1();
                double s = ((Number) pair2.component2()).doubleValue();
                if (s < 0.5d || relevant.size() == 8) {
                    break;
                }
                if (!item.getPinned() && build$procedureFits(procedures, item)) {
                    if (item.getKind() == MemoryKind.procedure) {
                        procedures.element++;
                    }
                    relevant.add(item);
                }
            }
            List<MemoryItem> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.plus((Collection) pinned, (Iterable) relevant));
            while (!mutableList.isEmpty()) {
                Pair<String, List<String>> pairRender = render(mutableList, rewrite);
                String message = pairRender.component1();
                List<String> listComponent2 = pairRender.component2();
                if (TokenEstimate.INSTANCE.of(message) <= 800) {
                    return new MemoryBlock(message, listComponent2);
                }
                mutableList.remove(CollectionsKt.getLastIndex(mutableList));
            }
            return new MemoryBlock(null, CollectionsKt.emptyList());
        }
        return it;
    }

    private static final boolean build$procedureFits(Ref.IntRef procedures, MemoryItem m) {
        return m.getKind() != MemoryKind.procedure || procedures.element < 3;
    }

    private final MemoryBlock full(List<MemoryItem> active, Function1<? super String, String> rewrite) {
        Pair pairOrdered$default = ordered$default(this, active, 0, 2, null);
        List allFacts = (List) pairOrdered$default.component1();
        List allProcedures = (List) pairOrdered$default.component2();
        List facts = CollectionsKt.toMutableList((Collection) allFacts);
        List procedures = CollectionsKt.toMutableList((Collection) allProcedures);
        while (true) {
            if (facts.isEmpty() && procedures.isEmpty()) {
                return null;
            }
            Pair<String, List<String>> pairRender = render(CollectionsKt.plus((Collection) facts, (Iterable) procedures), rewrite);
            String message = pairRender.component1();
            List<String> listComponent2 = pairRender.component2();
            if (TokenEstimate.INSTANCE.of(message) <= 4000) {
                return new MemoryBlock(message, listComponent2);
            }
        }
    }

    private final MemoryBlock fullIfFits(List<MemoryItem> active, Function1<? super String, String> rewrite) {
        Pair<List<MemoryItem>, List<MemoryItem>> pairOrdered = ordered(active, Integer.MAX_VALUE);
        Pair<String, List<String>> pairRender = render(CollectionsKt.plus((Collection) pairOrdered.component1(), (Iterable) pairOrdered.component2()), rewrite);
        String message = pairRender.component1();
        List<String> listComponent2 = pairRender.component2();
        if (TokenEstimate.INSTANCE.of(message) <= 4000) {
            return new MemoryBlock(message, listComponent2);
        }
        return null;
    }

    static /* synthetic */ Pair ordered$default(MemoryContext memoryContext, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        return memoryContext.ordered(list, i);
    }

    private final Pair<List<MemoryItem>, List<MemoryItem>> ordered(List<MemoryItem> active, int maxProcedures) {
        final Comparator comparator = new Comparator() { // from class: com.mibot.core.memory.MemoryContext$ordered$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MemoryItem it = (MemoryItem) t2;
                Boolean boolValueOf = Boolean.valueOf(it.getPinned());
                MemoryItem it2 = (MemoryItem) t;
                return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(it2.getPinned()));
            }
        };
        Iterable sorted = CollectionsKt.sortedWith(active, new Comparator() { // from class: com.mibot.core.memory.MemoryContext$ordered$$inlined$thenByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                MemoryItem it = (MemoryItem) t2;
                Long lValueOf = Long.valueOf(it.getUpdatedAt());
                MemoryItem it2 = (MemoryItem) t;
                return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it2.getUpdatedAt()));
            }
        });
        Iterable $this$filter$iv = sorted;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            MemoryItem it2 = (MemoryItem) element$iv$iv;
            if (it2.getKind() != MemoryKind.procedure) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Collection destination$iv$iv2 = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = sorted;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            MemoryItem it3 = (MemoryItem) element$iv$iv2;
            if (it3.getKind() == MemoryKind.procedure) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return TuplesKt.to(destination$iv$iv2, CollectionsKt.take((List) destination$iv$iv3, maxProcedures));
    }

    private final Pair<String, List<String>> render(List<MemoryItem> items, final Function1<? super String, String> rewrite) {
        List<MemoryItem> $this$partition$iv = items;
        ArrayList first$iv = new ArrayList();
        ArrayList second$iv = new ArrayList();
        Iterator it = $this$partition$iv.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object element$iv = it.next();
            MemoryItem it2 = (MemoryItem) element$iv;
            if (it2.getKind() == MemoryKind.procedure) {
                first$iv.add(element$iv);
            } else {
                second$iv.add(element$iv);
            }
        }
        Pair pair = new Pair(first$iv, second$iv);
        List procedures = (List) pair.component1();
        List facts = (List) pair.component2();
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(FACTS_HEADER, facts), TuplesKt.to(PROCEDURES_HEADER, procedures)});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it3 = (Pair) element$iv$iv;
            if (!((Collection) it3.getSecond()).isEmpty()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List sections = (List) destination$iv$iv;
        String message = CollectionsKt.joinToString$default(sections, "\n\n", null, null, 0, null, new Function1() { // from class: com.mibot.core.memory.MemoryContext$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryContext.render$lambda$15(rewrite, (Pair) obj);
            }
        }, 30, null);
        Iterable $this$map$iv = CollectionsKt.plus((Collection) facts, (Iterable) procedures);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            MemoryItem it4 = (MemoryItem) item$iv$iv;
            destination$iv$iv2.add(it4.getId());
        }
        return TuplesKt.to(message, (List) destination$iv$iv2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$15(final Function1 $rewrite, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String header = (String) pair.component1();
        List list = (List) pair.component2();
        return header + StringUtils.LF + CollectionsKt.joinToString$default(CollectionsKt.withIndex(list), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.memory.MemoryContext$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MemoryContext.render$lambda$15$lambda$14($rewrite, (IndexedValue) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$15$lambda$14(Function1 $rewrite, IndexedValue indexedValue) {
        Intrinsics.checkNotNullParameter(indexedValue, "<destruct>");
        int i = indexedValue.getIndex();
        MemoryItem m = (MemoryItem) indexedValue.component2();
        return (i + 1) + ". " + (m.getKind() == MemoryKind.procedure ? (String) $rewrite.invoke(m.getContent()) : m.getContent());
    }
}
