package com.mibot.core.replay;

import com.mibot.core.knowledge.KnowledgeEntry;
import com.mibot.core.knowledge.KnowledgeStore;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RouteMatcher.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/replay/RouteMatcher;", "", "model", "Lcom/mibot/core/model/ChatModel;", "store", "Lcom/mibot/core/replay/RouteStore;", "knowledge", "Lcom/mibot/core/knowledge/KnowledgeStore;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/replay/RouteStore;Lcom/mibot/core/knowledge/KnowledgeStore;)V", "getStore", "()Lcom/mibot/core/replay/RouteStore;", "candidates", "", "Lcom/mibot/core/replay/Route;", "goal", "", "limit", "", "choose", "Lcom/mibot/core/replay/RouteChoice;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteMatcher {
    public static final double MIN_SIMILARITY = 0.3d;
    public static final long TIMEOUT_MS = 20000;
    private final KnowledgeStore knowledge;
    private final ChatModel model;
    private final RouteStore store;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex SLOT = new Regex("\\{\\d+\\}");
    private static final Regex SLOT_N = new Regex("\\{(\\d+)\\}");
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.replay.RouteMatcher$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RouteMatcher.PROMPT_delegate$lambda$8();
        }
    });

    /* JADX INFO: renamed from: com.mibot.core.replay.RouteMatcher$choose$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteMatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.replay.RouteMatcher", f = "RouteMatcher.kt", i = {0, 0}, l = {45}, m = "choose", n = {"goal", "list"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteMatcher.this.choose(null, this);
        }
    }

    public RouteMatcher(ChatModel model, RouteStore store, KnowledgeStore knowledge) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(store, "store");
        this.model = model;
        this.store = store;
        this.knowledge = knowledge;
    }

    public final RouteStore getStore() {
        return this.store;
    }

    public static /* synthetic */ List candidates$default(RouteMatcher routeMatcher, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 5;
        }
        return routeMatcher.candidates(str, i);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0170 A[SYNTHETIC] */
    public final List<Route> candidates(String goal, int limit) throws IOException {
        Set apps;
        Iterable $this$filter$iv;
        boolean z;
        boolean z2;
        Iterable iterableMatchTask$default;
        Intrinsics.checkNotNullParameter(goal, "goal");
        KnowledgeStore knowledgeStore = this.knowledge;
        if (knowledgeStore == null || (iterableMatchTask$default = KnowledgeStore.matchTask$default(knowledgeStore, goal, Integer.MAX_VALUE, null, 4, null)) == null) {
            apps = null;
        } else {
            Iterable $this$flatMap$iv = iterableMatchTask$default;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$flatMap$iv.iterator();
            while (it.hasNext()) {
                Iterable list$iv$iv = ((KnowledgeEntry) it.next()).getPackages();
                CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }
            apps = CollectionsKt.toSet((List) destination$iv$iv);
        }
        if (apps == null) {
            apps = SetsKt.emptySet();
        }
        Set<String> setBigrams$core = INSTANCE.bigrams$core(goal);
        Iterable $this$filter$iv2 = this.store.all();
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            if (!((Route) element$iv$iv).getDisabled()) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Route it2 = (Route) item$iv$iv;
            destination$iv$iv3.add(TuplesKt.to(it2, Double.valueOf(INSTANCE.jaccard$core(setBigrams$core, INSTANCE.bigrams$core(SLOT.replace(it2.getTemplate(), "\u0000"))))));
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv3 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv3) {
            Pair pair = (Pair) element$iv$iv2;
            Route r = (Route) pair.component1();
            double sim = ((Number) pair.component2()).doubleValue();
            if (sim < 0.3d) {
                Iterable $this$any$iv = r.getPackages();
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    $this$filter$iv = $this$filter$iv3;
                    z2 = false;
                } else {
                    Iterator it3 = $this$any$iv.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            $this$filter$iv = $this$filter$iv3;
                            z2 = false;
                            break;
                        }
                        Object element$iv = it3.next();
                        $this$filter$iv = $this$filter$iv3;
                        String p0 = (String) element$iv;
                        if (apps.contains(p0)) {
                            z2 = true;
                            break;
                        }
                        $this$filter$iv3 = $this$filter$iv;
                    }
                }
                if (!z2) {
                    z = false;
                }
                if (z) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv;
            } else {
                $this$filter$iv = $this$filter$iv3;
            }
            z = true;
            if (z) {
                destination$iv$iv4.add(element$iv$iv2);
            }
            $this$filter$iv3 = $this$filter$iv;
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv4;
        Iterable $this$map$iv2 = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.core.replay.RouteMatcher$candidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it4 = (Pair) t2;
                Double d = (Double) it4.getSecond();
                Pair it5 = (Pair) t;
                return ComparisonsKt.compareValues(d, (Double) it5.getSecond());
            }
        }), limit);
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            destination$iv$iv5.add((Route) ((Pair) item$iv$iv2).getFirst());
        }
        return (List) destination$iv$iv5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object choose(String goal, Continuation<? super RouteChoice> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        String goal2;
        List<Route> list;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    List<Route> listCandidates$default = candidates$default(this, goal, 0, 2, null);
                    if (listCandidates$default.isEmpty()) {
                        return null;
                    }
                    String text = CollectionsKt.joinToString$default(CollectionsKt.withIndex(listCandidates$default), StringUtils.LF, "用户原话:" + goal + "\n\n做法模板:\n", null, 0, null, new Function1() { // from class: com.mibot.core.replay.RouteMatcher$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RouteMatcher.choose$lambda$6((IndexedValue) obj);
                        }
                    }, 28, null);
                    RouteMatcher$choose$reply$1 routeMatcher$choose$reply$1 = new RouteMatcher$choose$reply$1(this, text, null);
                    anonymousClass2.L$0 = goal;
                    anonymousClass2.L$1 = listCandidates$default;
                    anonymousClass2.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(20000L, routeMatcher$choose$reply$1, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    goal2 = goal;
                    list = listCandidates$default;
                    break;
                    break;
                case 1:
                    list = (List) anonymousClass2.L$1;
                    goal2 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithTimeoutOrNull = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ModelReply reply = (ModelReply) objWithTimeoutOrNull;
            if (reply == null) {
                return null;
            }
            Companion companion = INSTANCE;
            Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (element$iv$iv instanceof Part.Text) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return companion.parse$core(CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.replay.RouteMatcher$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RouteMatcher.choose$lambda$7((Part.Text) obj);
                }
            }, 30, null), list, goal2);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence choose$lambda$6(IndexedValue indexedValue) {
        Intrinsics.checkNotNullParameter(indexedValue, "<destruct>");
        int i = indexedValue.getIndex();
        Route r = (Route) indexedValue.component2();
        return (i + 1) + ". " + r.getTemplate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence choose$lambda$7(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: RouteMatcher.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0002J-\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001dJ\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001f2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0002\b J)\u0010!\u001a\u00020\u00052\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\u001fH\u0000¢\u0006\u0002\b$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/mibot/core/replay/RouteMatcher$Companion;", "", "<init>", "()V", "MIN_SIMILARITY", "", "TIMEOUT_MS", "", "SLOT", "Lkotlin/text/Regex;", "SLOT_N", "squash", "", "s", "occurrences", "", "v", "PROMPT", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "parse", "Lcom/mibot/core/replay/RouteChoice;", "text", "list", "", "Lcom/mibot/core/replay/Route;", "goal", "parse$core", "bigrams", "", "bigrams$core", "jaccard", "a", "b", "jaccard$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final String squash(String s) throws IOException {
            String $this$filterNotTo$iv$iv = s;
            Appendable destination$iv$iv = new StringBuilder();
            for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
            return $this$filterNot$iv;
        }

        private final int occurrences(String s, String v) {
            int n = 0;
            int i = StringsKt.indexOf$default((CharSequence) s, v, 0, false, 6, (Object) null);
            while (i >= 0) {
                n++;
                i = StringsKt.indexOf$default((CharSequence) s, v, i + 1, false, 4, (Object) null);
            }
            return n;
        }

        public final String getPROMPT() {
            return (String) RouteMatcher.PROMPT$delegate.getValue();
        }

        public final RouteChoice parse$core(String text, List<Route> list, String goal) {
            JsonObject o;
            JsonElement pick;
            Integer intOrNull;
            boolean z;
            String it;
            String contentOrNull;
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(goal, "goal");
            int start = StringsKt.indexOf$default((CharSequence) text, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
            int end = StringsKt.lastIndexOf$default((CharSequence) text, AbstractJsonLexerKt.END_OBJ, 0, false, 6, (Object) null);
            if (start >= 0 && end > start) {
                try {
                    Json.Companion companion = Json.INSTANCE;
                    String strSubstring = text.substring(start, end + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    JsonElement toJsonElement = companion.parseToJsonElement(strSubstring);
                    o = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
                } catch (Exception e) {
                    o = null;
                }
                if (o != null && (pick = (JsonElement) o.get((Object) "route")) != null && !(pick instanceof JsonNull)) {
                    JsonPrimitive jsonPrimitive = pick instanceof JsonPrimitive ? (JsonPrimitive) pick : null;
                    if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
                        return null;
                    }
                    int idx = intOrNull.intValue();
                    Route route = (Route) CollectionsKt.getOrNull(list, idx - 1);
                    if (route == null) {
                        return null;
                    }
                    Object obj = o.get((Object) "slots");
                    Iterable jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                    if (jsonArray == null) {
                        jsonArray = new JsonArray(CollectionsKt.emptyList());
                    }
                    Iterable $this$map$iv = jsonArray;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        JsonElement it2 = (JsonElement) item$iv$iv;
                        JsonObject o2 = o;
                        JsonPrimitive jsonPrimitive2 = it2 instanceof JsonPrimitive ? (JsonPrimitive) it2 : null;
                        if (jsonPrimitive2 == null) {
                            return null;
                        }
                        JsonPrimitive p = jsonPrimitive2;
                        if (!p.getIsString()) {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                            return null;
                        }
                        destination$iv$iv.add(contentOrNull);
                        o = o2;
                    }
                    final List slots = (List) destination$iv$iv;
                    if (slots.size() != route.getSlots()) {
                        return null;
                    }
                    List $this$any$iv = slots;
                    if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                        z = false;
                    } else {
                        Iterator it3 = $this$any$iv.iterator();
                        do {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv = it3.next();
                            it = (String) element$iv;
                            z = true;
                        } while (!(StringsKt.isBlank(it) || RouteMatcher.INSTANCE.occurrences(goal, it) != 1));
                    }
                    if (z) {
                        return null;
                    }
                    final Ref.BooleanRef unknown = new Ref.BooleanRef();
                    String filled = RouteMatcher.SLOT_N.replace(route.getTemplate(), new Function1() { // from class: com.mibot.core.replay.RouteMatcher$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RouteMatcher.Companion.parse$lambda$5(slots, unknown, (MatchResult) obj2);
                        }
                    });
                    if (unknown.element || !Intrinsics.areEqual(squash(filled), squash(goal))) {
                        return null;
                    }
                    return new RouteChoice(route, slots);
                }
                return null;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence parse$lambda$5(List $slots, Ref.BooleanRef $unknown, MatchResult m) {
            Intrinsics.checkNotNullParameter(m, "m");
            String str = (String) CollectionsKt.getOrNull($slots, Integer.parseInt(m.getGroupValues().get(1)) - 1);
            if (str == null) {
                Companion companion = RouteMatcher.INSTANCE;
                $unknown.element = true;
                str = "";
            }
            return str;
        }

        public final Set<String> bigrams$core(String s) throws IOException {
            Intrinsics.checkNotNullParameter(s, "s");
            CharSequence $this$filterNot$iv = s.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue($this$filterNot$iv, "toLowerCase(...)");
            CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
            Appendable destination$iv$iv = new StringBuilder();
            for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            Iterable $this$filter$iv = StringsKt.windowed$default(((StringBuilder) destination$iv$iv).toString(), 2, 0, false, 6, null);
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv) {
                String it = (String) element$iv$iv2;
                if (!StringsKt.contains$default((CharSequence) it, (char) 0, false, 2, (Object) null)) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            return CollectionsKt.toSet((List) destination$iv$iv2);
        }

        public final double jaccard$core(Set<String> a, Set<String> b) {
            Intrinsics.checkNotNullParameter(a, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            if (a.isEmpty() || b.isEmpty()) {
                return 0.0d;
            }
            return ((double) CollectionsKt.intersect(a, b).size()) / ((double) CollectionsKt.union(a, b).size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$8() {
        return Prompts.INSTANCE.role("route_match");
    }
}
