package com.mibot.core.prompt;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Feedback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00120\u00052\u0006\u0010\u0013\u001a\u00020\u0006J\u0011\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0086\u0002JC\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062.\u0010\u0017\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00120\u0018\"\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0006J\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u001d\u001a\u00020\u0006J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/mibot/core/prompt/Feedback;", "", "<init>", "()V", "FILES", "", "", "getFILES", "()Ljava/util/List;", "HEADING", "Lkotlin/text/Regex;", "entries", "", "getEntries", "()Ljava/util/Map;", "entries$delegate", "Lkotlin/Lazy;", "parse", "Lkotlin/Pair;", "text", "get", "key", "format", "vars", "", "(Ljava/lang/String;[Lkotlin/Pair;)Ljava/lang/String;", "has", "", "section", "prefix", "keys", "", "getKeys", "()Ljava/util/Set;", "raw", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Feedback {
    public static final Feedback INSTANCE = new Feedback();
    private static final List<String> FILES = CollectionsKt.listOf((Object[]) new String[]{"tools", "loop"});
    private static final Regex HEADING = new Regex("^## ([a-z0-9_.]+)$");

    /* JADX INFO: renamed from: entries$delegate, reason: from kotlin metadata */
    private static final Lazy entries = LazyKt.lazy(new Function0() { // from class: com.mibot.core.prompt.Feedback$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Feedback.entries_delegate$lambda$2();
        }
    });

    private Feedback() {
    }

    public final List<String> getFILES() {
        return FILES;
    }

    private final Map<String, String> getEntries() {
        return (Map) entries.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinkedHashMap entries_delegate$lambda$2() {
        LinkedHashMap out = new LinkedHashMap();
        for (String f : FILES) {
            Iterable $this$forEach$iv = INSTANCE.parse(Prompts.INSTANCE.read("feedback/" + f + ".md"));
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                String k = (String) pair.component1();
                String v = (String) pair.component2();
                if (!(out.put(k, v) == null)) {
                    throw new IllegalStateException(("duplicate feedback key " + k).toString());
                }
            }
        }
        return out;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    public final List<Pair<String, String>> parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List out = new ArrayList();
        Ref.ObjectRef key = new Ref.ObjectRef();
        List body = new ArrayList();
        for (String line : StringsKt.lines(text)) {
            MatchResult m = HEADING.matchEntire(line);
            if (m != null) {
                parse$flush(key, body, out);
                key.element = m.getGroupValues().get(1);
            } else if (key.element != 0) {
                body.add(line);
            }
        }
        parse$flush(key, body, out);
        return out;
    }

    private static final void parse$flush(Ref.ObjectRef<String> objectRef, List<String> list, List<Pair<String, String>> list2) {
        String it = objectRef.element;
        if (it != null) {
            list2.add(TuplesKt.to(it, StringsKt.trim(CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null), '\n')));
        }
        list.clear();
    }

    public final String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Prompts.INSTANCE.fill(raw(key), MapsKt.emptyMap());
    }

    public final String format(String key, Pair<String, ? extends Object>... vars) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(vars, "vars");
        return Prompts.INSTANCE.fill(raw(key), MapsKt.toMap(vars));
    }

    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getEntries().containsKey(key);
    }

    public final Map<String, String> section(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Map<String, String> entries2 = getEntries();
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, String> entry : entries2.entrySet()) {
            String it = entry.getKey();
            if (StringsKt.startsWith$default(it, prefix, false, 2, (Object) null)) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$mapKeys$iv = result$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapKeys$iv.size()));
        Iterable $this$associateByTo$iv$iv$iv = $this$mapKeys$iv.entrySet();
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Map.Entry it2 = (Map.Entry) element$iv$iv$iv;
            Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
            destination$iv$iv.put(StringsKt.removePrefix((String) it2.getKey(), (CharSequence) prefix), it$iv$iv.getValue());
        }
        return destination$iv$iv;
    }

    public final Set<String> getKeys() {
        return getEntries().keySet();
    }

    private final String raw(String key) {
        String str = getEntries().get(key);
        if (str != null) {
            return str;
        }
        throw new IllegalStateException(("missing feedback " + key).toString());
    }
}
