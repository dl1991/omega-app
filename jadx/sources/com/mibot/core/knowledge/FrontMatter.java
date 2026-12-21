package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FrontMatter.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/mibot/core/knowledge/FrontMatter;", "", "<init>", "()V", "parse", "Lkotlin/Pair;", "", "", "md", "splitList", "", "s", "unquote", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrontMatter {
    public static final FrontMatter INSTANCE = new FrontMatter();

    private FrontMatter() {
    }

    public final Pair<Map<String, Object>, String> parse(String md) {
        Object element$iv;
        Object objUnquote;
        int it;
        Intrinsics.checkNotNullParameter(md, "md");
        String text = StringsKt.replace$default(StringsKt.removePrefix(md, (CharSequence) "\ufeff"), "\r\n", StringUtils.LF, false, 4, (Object) null);
        int i = 2;
        Object obj = null;
        if (!StringsKt.startsWith$default(text, "---\n", false, 2, (Object) null)) {
            return TuplesKt.to(MapsKt.emptyMap(), text);
        }
        List lines = StringsKt.split$default((CharSequence) text, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        Iterable $this$firstOrNull$iv = RangesKt.until(1, lines.size());
        Iterator<Integer> it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = ((Number) element$iv).intValue();
        } while (!Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) lines.get(it)).toString(), "---"));
        Integer num = (Integer) element$iv;
        if (num == null) {
            return TuplesKt.to(MapsKt.emptyMap(), text);
        }
        int end = num.intValue();
        LinkedHashMap map = new LinkedHashMap();
        Iterator it3 = lines.subList(1, end).iterator();
        while (it3.hasNext()) {
            String line = (String) it3.next();
            if (StringsKt.isBlank(line)) {
                i = 2;
                obj = null;
            } else if (!StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) line).toString(), "#", false, i, obj)) {
                int i2 = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                if (i2 > 0) {
                    String strSubstring = line.substring(0, i2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String key = StringsKt.trim((CharSequence) strSubstring).toString();
                    String strSubstring2 = line.substring(i2 + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String raw = StringsKt.trim((CharSequence) strSubstring2).toString();
                    LinkedHashMap linkedHashMap = map;
                    Iterator it4 = it3;
                    if (StringsKt.startsWith$default(raw, "[", false, i, obj) && StringsKt.endsWith$default(raw, "]", false, i, obj)) {
                        String strSubstring3 = raw.substring(1, raw.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        Iterable $this$map$iv = splitList(strSubstring3);
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String p0 = (String) item$iv$iv;
                            destination$iv$iv.add(unquote(p0));
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            Iterable $this$filter$iv2 = $this$filter$iv;
                            String it5 = (String) element$iv$iv;
                            if (it5.length() > 0) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                            $this$filter$iv = $this$filter$iv2;
                        }
                        objUnquote = (List) destination$iv$iv2;
                    } else {
                        objUnquote = unquote(raw);
                    }
                    linkedHashMap.put(key, objUnquote);
                    it3 = it4;
                    i = 2;
                    obj = null;
                } else {
                    i = 2;
                    obj = null;
                }
            }
        }
        return TuplesKt.to(map, StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(CollectionsKt.drop(lines, end + 1), StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
    }

    private final List<String> splitList(String s) {
        List out = new ArrayList();
        StringBuilder cur = new StringBuilder();
        Character quote = null;
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            if (quote != null) {
                cur.append(c);
                if (c == quote.charValue()) {
                    quote = null;
                }
                Unit unit = Unit.INSTANCE;
            } else if (c == '\"' || c == '\'') {
                quote = Character.valueOf(c);
                cur.append(c);
            } else if (c == ',') {
                out.add(cur.toString());
                StringsKt.clear(cur);
            } else {
                cur.append(c);
            }
        }
        out.add(cur.toString());
        return out;
    }

    private final String unquote(String s) {
        String t = StringsKt.trim((CharSequence) s).toString();
        if (t.length() < 2 || !((t.charAt(0) == '\"' || t.charAt(0) == '\'') && StringsKt.last(t) == t.charAt(0))) {
            return t;
        }
        String strSubstring = t.substring(1, t.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
