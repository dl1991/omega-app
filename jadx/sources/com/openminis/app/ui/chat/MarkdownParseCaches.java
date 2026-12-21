package com.openminis.app.ui.chat;

import android.os.Looper;
import androidx.compose.ui.text.AnnotatedString;
import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.logging.AppLogger;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\nJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0011\u001a\u00020\tJ\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\nJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0011\u001a\u00020\tJ*\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0002J\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\u0006\u0010 \u001a\u00020\tJ\u001c\u0010!\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\t2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\rJ\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\tJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010 \u001a\u00020\tJ\u001c\u0010$\u001a\u00020\u001a2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\nJ\u001c\u0010%\u001a\u00020\u001a2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/chat/MarkdownParseCaches;", "", "<init>", "()V", "CHAR_BUDGET_PER_CACHE", "", "inlineLru", "Lcom/openminis/app/ui/chat/MarkdownParseCaches$Lru;", "Lkotlin/Pair;", "", "Lcom/openminis/app/ui/chat/MdColors;", "Landroidx/compose/ui/text/AnnotatedString;", "mathLru", "", "blocksLru", "Lcom/openminis/app/ui/chat/MdBlock;", "inline", "text", "colors", "mathLatex", "INCREMENTAL_MIN_CHARS", "inlineIncremental", "mathLatexIncremental", "SLOW_PARSE_LOG_MS", "", "maybeLogSlowParse", "", "layer", "chars", "ms", "extra", "cachedBlocks", "raw", "putBlocks", "blocks", "removeBlocks", "prewarm", "prewarmLiveTail", "Lru", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MarkdownParseCaches {
    private static final int INCREMENTAL_MIN_CHARS = 1500;
    private static final long SLOW_PARSE_LOG_MS = 80;
    public static final MarkdownParseCaches INSTANCE = new MarkdownParseCaches();
    private static final int CHAR_BUDGET_PER_CACHE = 2000000;
    private static final Lru<Pair<String, MdColors>, AnnotatedString> inlineLru = new Lru<>(CHAR_BUDGET_PER_CACHE, new Function2() { // from class: com.openminis.app.ui.chat.MarkdownParseCaches$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(MarkdownParseCaches.inlineLru$lambda$0((Pair) obj, (AnnotatedString) obj2));
        }
    });
    private static final Lru<String, List<String>> mathLru = new Lru<>(CHAR_BUDGET_PER_CACHE, new Function2() { // from class: com.openminis.app.ui.chat.MarkdownParseCaches$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(MarkdownParseCaches.mathLru$lambda$1((String) obj, (List) obj2));
        }
    });
    private static final Lru<String, List<MdBlock>> blocksLru = new Lru<>(CHAR_BUDGET_PER_CACHE, new Function2() { // from class: com.openminis.app.ui.chat.MarkdownParseCaches$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(MarkdownParseCaches.blocksLru$lambda$2((String) obj, (List) obj2));
        }
    });

    private MarkdownParseCaches() {
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u001e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003j\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002`\u0004B)\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001c\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/MarkdownParseCaches$Lru;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "budget", "", "sizer", "Lkotlin/Function2;", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "value", "totalChars", "getTotalChars", "()I", "put", "key", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "clear", "", "removeEldestEntry", "", "eldest", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Lru<K, V> extends LinkedHashMap<K, V> {
        private final int budget;
        private final Function2<K, V, Integer> sizer;
        private int totalChars;

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
            return (Set<Map.Entry<K, V>>) getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, Object>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<Object> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<K> keySet() {
            return (Set<K>) getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<V> values() {
            return (Collection<V>) getValues();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Lru(int budget, Function2<? super K, ? super V, Integer> sizer) {
            super(64, 0.75f, true);
            Intrinsics.checkNotNullParameter(sizer, "sizer");
            this.budget = budget;
            this.sizer = sizer;
        }

        public final int getTotalChars() {
            return this.totalChars;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            V v = (V) super.put(key, value);
            if (v != null) {
                this.totalChars -= RangesKt.coerceAtLeast(((Number) this.sizer.invoke(key, v)).intValue(), 0);
            }
            this.totalChars += RangesKt.coerceAtLeast(this.sizer.invoke(key, value).intValue(), 0);
            while (this.totalChars > this.budget && size() > 1) {
                Map.Entry<K, V> next = entrySet().iterator().next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Map.Entry<K, V> entry = next;
                this.totalChars -= RangesKt.coerceAtLeast(this.sizer.invoke(entry.getKey(), entry.getValue()).intValue(), 0);
                entrySet().remove(entry);
            }
            return v;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public V remove(Object key) {
            V v = (V) super.remove(key);
            if (v == null) {
                return null;
            }
            this.totalChars -= RangesKt.coerceAtLeast(((Number) this.sizer.invoke((K) key, v)).intValue(), 0);
            return v;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            super.clear();
            this.totalChars = 0;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int inlineLru$lambda$0(Pair k, AnnotatedString annotatedString) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(annotatedString, "<unused var>");
        return ((String) k.getFirst()).length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int mathLru$lambda$1(String k, List list) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return k.length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int blocksLru$lambda$2(String k, List list) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        return k.length();
    }

    public final AnnotatedString inline(String text, MdColors colors) {
        AnnotatedString it;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Pair<String, MdColors> pair = TuplesKt.to(text, colors);
        synchronized (inlineLru) {
            it = inlineLru.get(pair);
        }
        if (it != null) {
            return it;
        }
        long t0 = System.nanoTime();
        AnnotatedString computed = StreamingMarkdownTextKt.parseInline(text, colors);
        maybeLogSlowParse$default(this, "inline", text.length(), (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS), null, 8, null);
        synchronized (inlineLru) {
            inlineLru.put(pair, computed);
            Unit unit = Unit.INSTANCE;
        }
        return computed;
    }

    public final List<String> mathLatex(String text) {
        List<String> list;
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (mathLru) {
            list = mathLru.get(text);
        }
        if (list != null) {
            return list;
        }
        long t0 = System.nanoTime();
        List<String> listCollectInlineMathLatex = StreamingMarkdownTextKt.collectInlineMathLatex(text);
        maybeLogSlowParse$default(this, "math", text.length(), (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS), null, 8, null);
        synchronized (mathLru) {
            mathLru.put(text, listCollectInlineMathLatex);
            Unit unit = Unit.INSTANCE;
        }
        return listCollectInlineMathLatex;
    }

    public final AnnotatedString inlineIncremental(String text, MdColors colors) throws Throwable {
        AnnotatedString it;
        int split;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(colors, "colors");
        synchronized (inlineLru) {
            it = inlineLru.get(TuplesKt.to(text, colors));
        }
        if (it != null) {
            return it;
        }
        if (text.length() >= 1500 && (split = StreamingMarkdownTextKt.safeInlineSplitOffset(text)) > 0) {
            String strSubstring = text.substring(0, split);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            AnnotatedString prefixAnn = inline(strSubstring, colors);
            long t0 = System.nanoTime();
            String strSubstring2 = text.substring(split);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            AnnotatedString suffixAnn = StreamingMarkdownTextKt.parseInline(strSubstring2, colors);
            maybeLogSlowParse$default(this, "inline-incr", text.length() - split, (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS), null, 8, null);
            AnnotatedString.Builder $this$inlineIncremental_u24lambda_u2411 = new AnnotatedString.Builder(0, 1, null);
            $this$inlineIncremental_u24lambda_u2411.append(prefixAnn);
            $this$inlineIncremental_u24lambda_u2411.append(suffixAnn);
            return $this$inlineIncremental_u24lambda_u2411.toAnnotatedString();
        }
        return inline(text, colors);
    }

    public final List<String> mathLatexIncremental(String text) {
        List<String> list;
        int split;
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (mathLru) {
            list = mathLru.get(text);
        }
        if (list != null) {
            return list;
        }
        if (text.length() >= 1500 && (split = StreamingMarkdownTextKt.safeInlineSplitOffset(text)) > 0) {
            String strSubstring = text.substring(0, split);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List<String> listMathLatex = mathLatex(strSubstring);
            String strSubstring2 = text.substring(split);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            List<String> listCollectInlineMathLatex = StreamingMarkdownTextKt.collectInlineMathLatex(strSubstring2);
            return listCollectInlineMathLatex.isEmpty() ? listMathLatex : CollectionsKt.plus((Collection) listMathLatex, (Iterable) listCollectInlineMathLatex);
        }
        return mathLatex(text);
    }

    static /* synthetic */ void maybeLogSlowParse$default(MarkdownParseCaches markdownParseCaches, String str, int i, long j, String str2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        markdownParseCaches.maybeLogSlowParse(str, i, j, str2);
    }

    private final void maybeLogSlowParse(String layer, int chars, long ms, String extra) {
        String thread;
        if (ms < 80) {
            return;
        }
        if (Looper.getMainLooper().isCurrentThread()) {
            thread = "main";
        } else {
            thread = Thread.currentThread().getName();
        }
        AppLogger.INSTANCE.info("JankDiag", "[JankDiag] slow markdown parse layer=" + layer + " chars=" + chars + " ms=" + ms + " thread=" + thread + extra);
    }

    public final List<MdBlock> cachedBlocks(String raw) {
        List<MdBlock> list;
        Intrinsics.checkNotNullParameter(raw, "raw");
        synchronized (blocksLru) {
            list = blocksLru.get(raw);
        }
        return list;
    }

    public final void putBlocks(String raw, List<? extends MdBlock> blocks) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        synchronized (blocksLru) {
            blocksLru.put(raw, blocks);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeBlocks(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        synchronized (blocksLru) {
            blocksLru.remove(raw);
        }
    }

    public final List<MdBlock> blocks(String raw) {
        List<MdBlock> list;
        Intrinsics.checkNotNullParameter(raw, "raw");
        synchronized (blocksLru) {
            list = blocksLru.get(raw);
        }
        if (list != null) {
            return list;
        }
        long t0 = System.nanoTime();
        List<MdBlock> markdownBlocksBlocking = StreamingMarkdownTextKt.parseMarkdownBlocksBlocking(raw);
        maybeLogSlowParse("blocks", raw.length(), (System.nanoTime() - t0) / ((long) DurationKt.NANOS_IN_MILLIS), " blocks=" + markdownBlocksBlocking.size());
        synchronized (blocksLru) {
            blocksLru.put(raw, markdownBlocksBlocking);
            Unit unit = Unit.INSTANCE;
        }
        return markdownBlocksBlocking;
    }

    public final void prewarm(List<? extends MdBlock> blocks, MdColors colors) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Iterator<? extends MdBlock> it = blocks.iterator();
        while (it.hasNext()) {
            MdBlock b = it.next();
            if (b instanceof MdBlock.Paragraph) {
                inline(b.getRaw(), colors);
                mathLatex(b.getRaw());
            } else if (b instanceof MdBlock.Heading) {
                inline(((MdBlock.Heading) b).getText(), colors);
                mathLatex(((MdBlock.Heading) b).getText());
            } else if (b instanceof MdBlock.UnorderedList) {
                Iterable $this$forEach$iv = ((MdBlock.UnorderedList) b).getItems();
                for (Object element$iv : $this$forEach$iv) {
                    ListItem it2 = (ListItem) element$iv;
                    INSTANCE.inline(it2.getText(), colors);
                    INSTANCE.mathLatex(it2.getText());
                    INSTANCE.prewarm(it2.getChildren(), colors);
                }
            } else if (b instanceof MdBlock.OrderedList) {
                Iterable $this$forEach$iv2 = ((MdBlock.OrderedList) b).getItems();
                for (Object element$iv2 : $this$forEach$iv2) {
                    ListItem it3 = (ListItem) element$iv2;
                    INSTANCE.inline(it3.getText(), colors);
                    INSTANCE.mathLatex(it3.getText());
                    INSTANCE.prewarm(it3.getChildren(), colors);
                }
            } else if (b instanceof MdBlock.TaskList) {
                Iterable $this$forEach$iv3 = ((MdBlock.TaskList) b).getItems();
                for (Object element$iv3 : $this$forEach$iv3) {
                    TaskItem it4 = (TaskItem) element$iv3;
                    INSTANCE.inline(it4.getText(), colors);
                    INSTANCE.mathLatex(it4.getText());
                    INSTANCE.prewarm(it4.getChildren(), colors);
                }
            } else if (b instanceof MdBlock.Table) {
                Iterable $this$forEach$iv4 = ((MdBlock.Table) b).getHeaders();
                for (Object element$iv4 : $this$forEach$iv4) {
                    String it5 = (String) element$iv4;
                    INSTANCE.inline(it5, colors);
                    INSTANCE.mathLatex(it5);
                }
                Iterable $this$forEach$iv5 = ((MdBlock.Table) b).getRows();
                for (Object element$iv5 : $this$forEach$iv5) {
                    Iterable row = (List) element$iv5;
                    Iterable $this$forEach$iv6 = row;
                    for (Object element$iv6 : $this$forEach$iv6) {
                        String it6 = (String) element$iv6;
                        INSTANCE.inline(it6, colors);
                        INSTANCE.mathLatex(it6);
                        it = it;
                    }
                }
            } else {
                Iterator<? extends MdBlock> it7 = it;
                if (b instanceof MdBlock.BlockQuote) {
                    prewarm(((MdBlock.BlockQuote) b).getInnerBlocks(), colors);
                    it = it7;
                } else {
                    it = it7;
                }
            }
        }
    }

    public final void prewarmLiveTail(List<? extends MdBlock> blocks, MdColors colors) throws Throwable {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Object objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) blocks);
        MdBlock.Paragraph last = objLastOrNull instanceof MdBlock.Paragraph ? (MdBlock.Paragraph) objLastOrNull : null;
        if (last == null) {
            return;
        }
        AnnotatedString ann = inlineIncremental(last.getRaw(), colors);
        synchronized (inlineLru) {
            inlineLru.put(TuplesKt.to(last.getRaw(), colors), ann);
            Unit unit = Unit.INSTANCE;
        }
        List<String> listMathLatexIncremental = mathLatexIncremental(last.getRaw());
        synchronized (mathLru) {
            mathLru.put(last.getRaw(), listMathLatexIncremental);
            Unit unit2 = Unit.INSTANCE;
        }
    }
}
