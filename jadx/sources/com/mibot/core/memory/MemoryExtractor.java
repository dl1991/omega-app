package com.mibot.core.memory;

import com.mibot.core.model.Author;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelJson;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Prompts;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@¢\u0006\u0002\u0010\u0012JJ\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J*\u0010\u001a\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/memory/MemoryExtractor;", "", "model", "Lcom/mibot/core/model/ChatModel;", "<init>", "(Lcom/mibot/core/model/ChatModel;)V", "extract", "", "Lcom/mibot/core/memory/Change;", "utterances", "", "related", "Lcom/mibot/core/memory/MemoryItem;", "store", "Lcom/mibot/core/memory/MemoryStore;", "source", "Lkotlin/Function1;", "Lcom/mibot/core/memory/MemorySource;", "(Ljava/util/List;Ljava/util/List;Lcom/mibot/core/memory/MemoryStore;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apply", "o", "Lkotlinx/serialization/json/JsonObject;", "labels", "", "said", "Lcom/mibot/core/memory/UserUtterances;", "request", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryExtractor {
    public static final int MAX_OPS = 5;
    public static final int MAX_RELATED = 10;
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex FORGET = new Regex("忘|别记|删|不用记|forget", RegexOption.IGNORE_CASE);
    private static final Regex ONE_OFF = new Regex("这次|这一次|今天先|this time", RegexOption.IGNORE_CASE);
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.mibot.core.memory.MemoryExtractor$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MemoryExtractor.PROMPT_delegate$lambda$18();
        }
    });

    /* JADX INFO: renamed from: com.mibot.core.memory.MemoryExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryExtractor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.memory.MemoryExtractor", f = "MemoryExtractor.kt", i = {0, 0, 0, 0, 0}, l = {51}, m = "extract", n = {"this", "utterances", "store", "source", "labels"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoryExtractor.this.extract(null, null, null, null, this);
        }
    }

    public MemoryExtractor(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0167  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0180 A[LOOP:0: B:58:0x017a->B:60:0x0180, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab A[SYNTHETIC] */
    public final Object extract(List<String> list, List<MemoryItem> list2, MemoryStore store, Function1<? super String, MemorySource> function1, Continuation<? super List<? extends Change>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        boolean z;
        String it;
        Map<String, MemoryItem> map;
        MemoryExtractor memoryExtractor;
        Function1<? super String, MemorySource> function2;
        List utterances;
        MemoryStore store2;
        Object objCompleteParsed;
        List ops;
        Map<String, MemoryItem> map2;
        Function1<? super String, MemorySource> function3;
        MemoryStore store3;
        MemoryExtractor memoryExtractor2;
        UserUtterances $this$extract_u24lambda_u242;
        Collection destination$iv$iv;
        Change changeApply;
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
                    List<String> $this$none$iv = list;
                    if (($this$none$iv instanceof Collection) && $this$none$iv.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it2 = $this$none$iv.iterator();
                        do {
                            if (it2.hasNext()) {
                                Object element$iv = it2.next();
                                it = (String) element$iv;
                                z = false;
                            } else {
                                z = true;
                            }
                        } while (!(!StringsKt.isBlank(it)));
                    }
                    if (z) {
                        return CollectionsKt.emptyList();
                    }
                    Iterable related = CollectionsKt.take(list2, 10);
                    Iterable $this$mapIndexed$iv = related;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                    int index$iv$iv = 0;
                    for (Object item$iv$iv : $this$mapIndexed$iv) {
                        int index$iv$iv2 = index$iv$iv + 1;
                        if (index$iv$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        MemoryItem m = (MemoryItem) item$iv$iv;
                        destination$iv$iv2.add(TuplesKt.to("#" + (index$iv$iv + 1), m));
                        index$iv$iv = index$iv$iv2;
                    }
                    Map<String, MemoryItem> map3 = MapsKt.toMap((List) destination$iv$iv2);
                    try {
                        ModelJson modelJson = ModelJson.INSTANCE;
                        ChatModel chatModel = this.model;
                        String prompt = INSTANCE.getPROMPT();
                        List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request(list, map3))), Author.Mika));
                        MemoryExtractor$extract$ops$1 memoryExtractor$extract$ops$1 = new MemoryExtractor$extract$ops$1(INSTANCE);
                        anonymousClass2.L$0 = this;
                        anonymousClass2.L$1 = list;
                        anonymousClass2.L$2 = store;
                        anonymousClass2.L$3 = function1;
                        anonymousClass2.L$4 = map3;
                        anonymousClass2.label = 1;
                        objCompleteParsed = modelJson.completeParsed(chatModel, prompt, listListOf, memoryExtractor$extract$ops$1, anonymousClass2);
                        if (objCompleteParsed == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        map = map3;
                        memoryExtractor = this;
                        function2 = function1;
                        utterances = list;
                        store2 = store;
                        ops = (List) objCompleteParsed;
                        map2 = map;
                        function3 = function2;
                        store3 = store2;
                        memoryExtractor2 = memoryExtractor;
                        if (ops == null) {
                            return CollectionsKt.emptyList();
                        }
                        $this$extract_u24lambda_u242 = new UserUtterances();
                        List $this$forEach$iv = utterances;
                        for (Object element$iv2 : $this$forEach$iv) {
                            String p0 = (String) element$iv2;
                            $this$extract_u24lambda_u242.add(p0);
                        }
                        Iterable $this$forEach$iv$iv$iv = CollectionsKt.take(ops, 5);
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                            JsonObject it3 = (JsonObject) element$iv$iv;
                            changeApply = memoryExtractor2.apply(it3, map2, $this$extract_u24lambda_u242, store3, function3);
                            if (changeApply != null) {
                                destination$iv$iv.add(changeApply);
                            }
                        }
                        return (List) destination$iv$iv;
                    } catch (Exception e) {
                        map = map3;
                        memoryExtractor = this;
                        function2 = function1;
                        utterances = list;
                        store2 = store;
                        ops = null;
                        map2 = map;
                        function3 = function2;
                        store3 = store2;
                        memoryExtractor2 = memoryExtractor;
                    }
                    break;
                case 1:
                    map = (Map) anonymousClass2.L$4;
                    function2 = (Function1) anonymousClass2.L$3;
                    store2 = (MemoryStore) anonymousClass2.L$2;
                    utterances = (List) anonymousClass2.L$1;
                    memoryExtractor = (MemoryExtractor) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        objCompleteParsed = $result;
                        ops = (List) objCompleteParsed;
                        map2 = map;
                        function3 = function2;
                        store3 = store2;
                        memoryExtractor2 = memoryExtractor;
                    } catch (Exception e2) {
                        ops = null;
                        map2 = map;
                        function3 = function2;
                        store3 = store2;
                        memoryExtractor2 = memoryExtractor;
                    }
                    if (ops == null) {
                        return CollectionsKt.emptyList();
                    }
                    $this$extract_u24lambda_u242 = new UserUtterances();
                    List $this$forEach$iv2 = utterances;
                    while (r8.hasNext()) {
                        String p1 = (String) element$iv2;
                        $this$extract_u24lambda_u242.add(p1);
                    }
                    Iterable $this$forEach$iv$iv$iv2 = CollectionsKt.take(ops, 5);
                    destination$iv$iv = new ArrayList();
                    while (r17.hasNext()) {
                        JsonObject it4 = (JsonObject) element$iv$iv;
                        changeApply = memoryExtractor2.apply(it4, map2, $this$extract_u24lambda_u242, store3, function3);
                        if (changeApply != null) {
                            destination$iv$iv.add(changeApply);
                        }
                    }
                    return (List) destination$iv$iv;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    private static final String apply$str(JsonObject $o, String k) {
        String contentOrNull;
        Object obj = $o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) contentOrNull).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:68:0x011b  */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v22 'it'  com.mibot.core.memory.MemoryKind, still in use, count: 2, list:
          (r9v22 'it' com.mibot.core.memory.MemoryKind) from 0x0101: PHI (r9 I:??) = (r9v14 'it' com.mibot.core.memory.MemoryKind), (r9v22 'it' com.mibot.core.memory.MemoryKind) binds: [B:55:0x0100, B:121:0x0101] A[DONT_GENERATE, DONT_INLINE]
          (r9v22 'it' com.mibot.core.memory.MemoryKind) from 0x00ef: INVOKE (r9v22 'it' com.mibot.core.memory.MemoryKind) VIRTUAL call: com.mibot.core.memory.MemoryKind.name():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:69)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    private final com.mibot.core.memory.Change apply(kotlinx.serialization.json.JsonObject r24, java.util.Map<java.lang.String, com.mibot.core.memory.MemoryItem> r25, com.mibot.core.memory.UserUtterances r26, com.mibot.core.memory.MemoryStore r27, kotlin.jvm.functions.Function1<? super java.lang.String, com.mibot.core.memory.MemorySource> r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.memory.MemoryExtractor.apply(kotlinx.serialization.json.JsonObject, java.util.Map, com.mibot.core.memory.UserUtterances, com.mibot.core.memory.MemoryStore, kotlin.jvm.functions.Function1):com.mibot.core.memory.Change");
    }

    private static final boolean apply$fromUser(List<String> list, UserUtterances $said, String quote, String content) {
        Iterable $this$all$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf(content), (Iterable) list);
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$all$iv) {
            String it = (String) element$iv;
            if (!$said.unsupportedSpecifics(it, quote).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private final String request(List<String> utterances, Map<String, MemoryItem> labels) {
        StringBuilder $this$request_u24lambda_u2417 = new StringBuilder();
        $this$request_u24lambda_u2417.append("用户本次说的话:").append('\n');
        List<String> $this$filter$iv = utterances;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEachIndexed$iv = (List) destination$iv$iv;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String u = (String) item$iv;
            $this$request_u24lambda_u2417.append((i + 1) + ". " + u).append('\n');
            i = index$iv;
        }
        $this$request_u24lambda_u2417.append('\n');
        if (labels.isEmpty()) {
            $this$request_u24lambda_u2417.append("已有的相关记忆:无");
        } else {
            $this$request_u24lambda_u2417.append("已有的相关记忆:").append('\n');
            for (Map.Entry<String, MemoryItem> entry : labels.entrySet()) {
                String label = entry.getKey();
                MemoryItem m = entry.getValue();
                $this$request_u24lambda_u2417.append(label + " [" + m.getKind().name() + "] " + m.getContent()).append('\n');
            }
        }
        return StringsKt.trimEnd((CharSequence) $this$request_u24lambda_u2417.toString()).toString();
    }

    /* JADX INFO: compiled from: MemoryExtractor.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011J\u001d\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/mibot/core/memory/MemoryExtractor$Companion;", "", "<init>", "()V", "MAX_OPS", "", "MAX_RELATED", "FORGET", "Lkotlin/text/Regex;", "ONE_OFF", "PROMPT", "", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "related", "", "Lcom/mibot/core/memory/MemoryItem;", "utterances", "items", "notes", "Lcom/mibot/core/memory/MemoryNote;", "changes", "Lcom/mibot/core/memory/Change;", "parse", "Lkotlinx/serialization/json/JsonObject;", "text", "parse$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getPROMPT() {
            return (String) MemoryExtractor.PROMPT$delegate.getValue();
        }

        public final List<MemoryItem> related(List<String> utterances, List<MemoryItem> items) {
            Intrinsics.checkNotNullParameter(utterances, "utterances");
            Intrinsics.checkNotNullParameter(items, "items");
            Iterable $this$map$iv = new MemoryIndex(items).search(CollectionsKt.joinToString$default(utterances, StringUtils.LF, null, null, 0, null, null, 62, null), 10, true);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Pair it = (Pair) item$iv$iv;
                destination$iv$iv.add((MemoryItem) it.getFirst());
            }
            return (List) destination$iv$iv;
        }

        public final List<MemoryNote> notes(List<? extends Change> changes) {
            MemoryNote memoryNote;
            Intrinsics.checkNotNullParameter(changes, "changes");
            List<? extends Change> $this$map$iv = changes;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Change c = (Change) item$iv$iv;
                if (c instanceof Change.Added) {
                    memoryNote = ((Change.Added) c).getItem().getStatus() == MemoryStatus.pending ? new MemoryNote(NoteKind.pending, ((Change.Added) c).getItem().getId(), ((Change.Added) c).getUndoToken(), ((Change.Added) c).getItem().getId()) : new MemoryNote(NoteKind.added, ((Change.Added) c).getItem().getId(), ((Change.Added) c).getUndoToken(), null);
                } else if (c instanceof Change.Updated) {
                    memoryNote = ((Change.Updated) c).getItem().getStatus() == MemoryStatus.pending ? new MemoryNote(NoteKind.pending, ((Change.Updated) c).getItem().getId(), ((Change.Updated) c).getUndoToken(), ((Change.Updated) c).getItem().getId()) : new MemoryNote(NoteKind.updated, ((Change.Updated) c).getItem().getId(), ((Change.Updated) c).getUndoToken(), null);
                } else {
                    if (!(c instanceof Change.Forgot)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    memoryNote = new MemoryNote(NoteKind.forgot, ((Change.Forgot) c).getBefore().getId(), ((Change.Forgot) c).getUndoToken(), null);
                }
                destination$iv$iv.add(memoryNote);
            }
            return (List) destination$iv$iv;
        }

        public final List<JsonObject> parse$core(String text) throws IOException {
            Intrinsics.checkNotNullParameter(text, "text");
            JsonObject obj = ModelJson.INSTANCE.firstObject(text);
            if (obj == null) {
                return null;
            }
            JsonElement jsonElementField = ModelJson.INSTANCE.field(obj, "ops", "operations");
            Iterable iterable = jsonElementField instanceof JsonArray ? (JsonArray) jsonElementField : null;
            if (iterable == null) {
                return null;
            }
            Iterable $this$mapNotNull$iv = iterable;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                JsonElement it = (JsonElement) element$iv$iv$iv;
                JsonObject jsonObject = it instanceof JsonObject ? (JsonObject) it : null;
                if (jsonObject != null) {
                    destination$iv$iv.add(jsonObject);
                }
            }
            return (List) destination$iv$iv;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$18() {
        return Prompts.INSTANCE.role("memory_extract");
    }
}
