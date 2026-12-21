package com.openminis.app.data.repository;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: SessionSearch.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0005J\u0016\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0005J,\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010(\u001a\u00020\bJ\u001e\u0010)\u001a\u0004\u0018\u00010\b2\u0006\u0010!\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\"\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00072\u0006\u0010!\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0018\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010-\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001e\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010-\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001d\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b0J\u0015\u00105\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0000¢\u0006\u0002\b6J\u0010\u00107\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/openminis/app/data/repository/SessionSearch;", "", "<init>", "()V", "MAX_TERMS", "", "searchTerms", "", "", SearchIntents.EXTRA_QUERY, "likePattern", "term", "searchArgs", "", "terms", "(Ljava/util/List;)[Ljava/lang/Object;", "anyLike", "column", "termCount", "visibleHitClause", "MAX_HIT_JSON_CHARS", "HIT_WINDOW_CHARS", "WINDOW_MARK", "cappedParts", "col", "visibleSearchSql", "legacySearchSql", "olderMatchesSql", "visibleOnly", "", "OLDER_LOOKBACK", "OLDER_LOOKBACK_SESSIONS", "searchHitLine", "text", "maxLength", "lead", "isNewline", "c", "", "toolInputStrings", "input", "firstHit", "hitRanges", "Lkotlin/ranges/IntRange;", "searchSnippet", "partsJson", "readable", "line", "readable$app_githubDebug", "MD_LINK", "Lkotlin/text/Regex;", "MD_EMPHASIS", "MD_LINE_PREFIX", "stripInlineMarkdown", "stripInlineMarkdown$app_githubDebug", "stripAttachedFiles", "ATTACHMENT_MARKERS", "stripAttachmentMarkers", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionSearch {
    public static final int HIT_WINDOW_CHARS = 4000;
    public static final int MAX_HIT_JSON_CHARS = 200000;
    public static final int MAX_TERMS = 10;
    public static final int OLDER_LOOKBACK = 20;
    public static final int OLDER_LOOKBACK_SESSIONS = 40;
    public static final String WINDOW_MARK = "#minis-search-window#";
    public static final SessionSearch INSTANCE = new SessionSearch();
    private static final Regex MD_LINK = new Regex("!?\\[([^\\]]*)]\\([^)]*\\)");
    private static final Regex MD_EMPHASIS = new Regex("(\\*\\*|__|~~|`)");
    private static final Regex MD_LINE_PREFIX = new Regex("^\\s*(#{1,6}\\s+|>\\s?|[-*+]\\s+|\\d+[.)]\\s+)");
    private static final List<Regex> ATTACHMENT_MARKERS = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("\\[attached [A-Za-z]+:[^\\]]*]"), new Regex("\\[image omitted to save context[^\\]]*]")});
    public static final int $stable = 8;

    private SessionSearch() {
    }

    public final List<String> searchTerms(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        HashSet seen = new HashSet();
        ArrayList out = new ArrayList();
        StringBuilder piece = new StringBuilder();
        int length = query.length();
        for (int i = 0; i < length; i++) {
            char c = query.charAt(i);
            if (!CharsKt.isWhitespace(c)) {
                piece.append(c);
            } else if (searchTerms$flush(piece, seen, out)) {
                return out;
            }
        }
        searchTerms$flush(piece, seen, out);
        return out;
    }

    private static final boolean searchTerms$flush(StringBuilder piece, HashSet<String> hashSet, ArrayList<String> arrayList) {
        if (piece.length() == 0) {
            return false;
        }
        String term = piece.toString();
        Intrinsics.checkNotNullExpressionValue(term, "toString(...)");
        piece.setLength(0);
        String lowerCase = term.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (hashSet.add(lowerCase)) {
            arrayList.add(term);
        }
        return arrayList.size() == 10;
    }

    public final String likePattern(String term) {
        Intrinsics.checkNotNullParameter(term, "term");
        StringBuilder escaped = new StringBuilder(term.length() + 2);
        int length = term.length();
        for (int i = 0; i < length; i++) {
            char c = term.charAt(i);
            switch (c) {
                case '%':
                case '\\':
                case '_':
                    escaped.append('\\');
                    break;
            }
            escaped.append(c);
        }
        return "%" + ((Object) escaped) + "%";
    }

    public final Object[] searchArgs(List<String> terms) {
        Intrinsics.checkNotNullParameter(terms, "terms");
        List<String> $this$map$iv = terms;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(INSTANCE.likePattern(it));
        }
        Collection $this$toTypedArray$iv = CollectionsKt.plus(destination$iv$iv, (Iterable) terms);
        return $this$toTypedArray$iv.toArray(new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence anyLike$lambda$1(String $column, int it) {
        return $column + " LIKE ?" + it + " ESCAPE '\\'";
    }

    public final String anyLike(final String column, int termCount) {
        Intrinsics.checkNotNullParameter(column, "column");
        return CollectionsKt.joinToString$default(new IntRange(1, Math.max(1, termCount)), " OR ", "(", ")", 0, null, new Function1() { // from class: com.openminis.app.data.repository.SessionSearch$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionSearch.anyLike$lambda$1(column, ((Integer) obj).intValue());
            }
        }, 24, null);
    }

    public final String visibleHitClause(int termCount) {
        return "\n        " + anyLike("m.parts_json", termCount) + " AND EXISTS (\n            SELECT 1 FROM json_each(m.parts_json) p\n            WHERE (json_extract(p.value, '$.type') = 'text' AND " + anyLike("json_extract(p.value, '$.value')", termCount) + ")\n               OR (json_extract(p.value, '$.type') = 'toolUse' AND " + anyLike("json_extract(p.value, '$.value.input')", termCount) + ")\n               OR (json_extract(p.value, '$.type') = 'toolResult' AND " + anyLike("json_extract(p.value, '$.value.output')", termCount) + "))\n    ";
    }

    public final String cappedParts(final String col, int termCount) {
        Intrinsics.checkNotNullParameter(col, "col");
        int n = Math.max(1, termCount);
        String firstHit = CollectionsKt.joinToString$default(new IntRange(n + 1, n * 2), ReadableCore.listSeparatorKey, "COALESCE(", ", 1)", 0, null, new Function1() { // from class: com.openminis.app.data.repository.SessionSearch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionSearch.cappedParts$lambda$2(col, ((Integer) obj).intValue());
            }
        }, 24, null);
        return "\n        CASE WHEN length(" + col + ") <= 200000 THEN " + col + "\n             ELSE '#minis-search-window#' || substr(" + col + ", max(1, " + firstHit + " - 1000), 4000)\n        END";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cappedParts$lambda$2(String $col, int it) {
        return "NULLIF(instr(lower(" + $col + "), lower(?" + it + ")), 0)";
    }

    public final String visibleSearchSql(int termCount) {
        return "\n        WITH newest AS (\n            SELECT m.session_id, m.parts_json, MAX(m.sort_order)\n            FROM messages m\n            WHERE " + visibleHitClause(termCount) + "\n            GROUP BY m.session_id)\n        SELECT s.*, " + cappedParts("n.parts_json", termCount) + " AS hit_parts_json\n        FROM sessions s\n        LEFT JOIN newest n ON n.session_id = s.id\n        WHERE " + anyLike("s.title", termCount) + " OR n.session_id IS NOT NULL\n        ORDER BY s.updated_at DESC\n    ";
    }

    public final String legacySearchSql(int termCount) {
        return "\n        SELECT s.*,\n               (SELECT " + cappedParts("m2.parts_json", termCount) + "\n                FROM messages m2\n                WHERE m2.session_id = s.id AND " + anyLike("m2.parts_json", termCount) + "\n                ORDER BY m2.sort_order DESC LIMIT 1) AS hit_parts_json\n        FROM sessions s\n        WHERE " + anyLike("s.title", termCount) + "\n           OR EXISTS (SELECT 1 FROM messages m WHERE m.session_id = s.id AND " + anyLike("m.parts_json", termCount) + ")\n        ORDER BY s.updated_at DESC\n    ";
    }

    public final String olderMatchesSql(boolean visibleOnly, int termCount) {
        int n = Math.max(1, termCount);
        return "\n        SELECT " + cappedParts("m.parts_json", n) + " AS parts_json FROM messages m\n        WHERE m.session_id = ?" + ((n * 2) + 1) + " AND " + (visibleOnly ? visibleHitClause(n) : anyLike("m.parts_json", n)) + "\n        ORDER BY m.sort_order DESC LIMIT 20\n    ";
    }

    public static /* synthetic */ String searchHitLine$default(SessionSearch sessionSearch, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 90;
        }
        if ((i3 & 8) != 0) {
            i2 = 18;
        }
        return sessionSearch.searchHitLine(str, str2, i, i2);
    }

    public final String searchHitLine(String text, String query, int maxLength, int lead) {
        int hit;
        int to;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(query, "query");
        String q = StringsKt.trim((CharSequence) query).toString();
        if ((q.length() == 0) || (hit = StringsKt.indexOf$default((CharSequence) text, q, 0, true, 2, (Object) null)) < 0) {
            return null;
        }
        int lineStart = hit;
        while (lineStart > 0 && !isNewline(text.charAt(lineStart - 1))) {
            lineStart--;
        }
        int lineEnd = q.length() + hit;
        while (lineEnd < text.length() && !isNewline(text.charAt(lineEnd))) {
            lineEnd++;
        }
        String line = text.substring(lineStart, lineEnd);
        Intrinsics.checkNotNullExpressionValue(line, "substring(...)");
        int cpCount = line.codePointCount(0, line.length());
        int hitStart = line.codePointCount(0, hit - lineStart);
        int hitLength = line.codePointCount(hit - lineStart, (hit - lineStart) + q.length());
        int from = 0;
        if (cpCount <= maxLength) {
            to = cpCount;
        } else {
            from = Math.max(0, hitStart - lead);
            int to2 = Math.min(cpCount, Math.max(from + maxLength, hitStart + hitLength));
            to = to2;
        }
        String window = line.substring(line.offsetByCodePoints(0, from), line.offsetByCodePoints(0, to));
        Intrinsics.checkNotNullExpressionValue(window, "substring(...)");
        String $this$trim$iv$iv = window;
        int endIndex$iv$iv = $this$trim$iv$iv.length() - 1;
        boolean startFound$iv$iv = false;
        int startIndex$iv$iv = 0;
        int endIndex$iv$iv2 = endIndex$iv$iv;
        while (startIndex$iv$iv <= endIndex$iv$iv2) {
            int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv2;
            char it = $this$trim$iv$iv.charAt(index$iv$iv);
            boolean match$iv$iv = it == ' ' || it == '\t';
            if (!startFound$iv$iv) {
                if (!match$iv$iv) {
                    startFound$iv$iv = true;
                } else {
                    startIndex$iv$iv++;
                }
            } else {
                if (!match$iv$iv) {
                    break;
                }
                endIndex$iv$iv2--;
            }
        }
        String body = $this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv2 + 1).toString();
        String window2 = StringsKt.contains((CharSequence) body, (CharSequence) q, true) ? body : window;
        String str = ToolTextTail.ELLIPSIS;
        String str2 = from > 0 ? ToolTextTail.ELLIPSIS : "";
        if (to >= cpCount) {
            str = "";
        }
        return str2 + window2 + str;
    }

    private final boolean isNewline(char c) {
        return c == '\n' || c == '\r' || c == 8232 || c == 8233 || c == 133;
    }

    public final List<String> toolInputStrings(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String trimmed = StringsKt.trim((CharSequence) input).toString();
        if ((trimmed.length() == 0) || !StringsKt.contains$default((CharSequence) "{[\"", trimmed.charAt(0), false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONTokener tokener = new JSONTokener(trimmed);
            Object root = tokener.nextValue();
            if (tokener.more()) {
                return CollectionsKt.emptyList();
            }
            List out = new ArrayList();
            toolInputStrings$walk(out, root);
            return out;
        } catch (Exception e) {
            return CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void toolInputStrings$walk(List<String> list, Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof JSONArray)) {
                if (!(obj instanceof JSONObject)) {
                    return;
                }
                Iterator<String> itKeys = ((JSONObject) obj).keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                Sequence $this$forEach$iv = SequencesKt.sorted(SequencesKt.asSequence(itKeys));
                for (Object element$iv : $this$forEach$iv) {
                    String it = (String) element$iv;
                    toolInputStrings$walk(list, ((JSONObject) obj).opt(it));
                }
                return;
            }
            int length = ((JSONArray) obj).length();
            for (int i = 0; i < length; i++) {
                toolInputStrings$walk(list, ((JSONArray) obj).opt(i));
            }
            return;
        }
        list.add(obj);
    }

    public final String firstHit(String text, List<String> terms) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(terms, "terms");
        List<String> $this$firstOrNull$iv = terms;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String it2 = (String) element$iv;
            boolean z = false;
            if ((it2.length() > 0) && StringsKt.contains((CharSequence) text, (CharSequence) it2, true)) {
                z = true;
            }
            if (z) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    public final List<IntRange> hitRanges(String text, List<String> terms) {
        int at;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(terms, "terms");
        ArrayList found = new ArrayList();
        for (String term : terms) {
            if (!(term.length() == 0)) {
                int from = 0;
                while (from < text.length() && (at = StringsKt.indexOf((CharSequence) text, term, from, true)) >= 0) {
                    found.add(RangesKt.until(at, term.length() + at));
                    from = at + term.length();
                }
            }
        }
        ArrayList $this$sortBy$iv = found;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith($this$sortBy$iv, new Comparator() { // from class: com.openminis.app.data.repository.SessionSearch$hitRanges$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    IntRange it = (IntRange) t;
                    IntRange it2 = (IntRange) t2;
                    return ComparisonsKt.compareValues(Integer.valueOf(it.getFirst()), Integer.valueOf(it2.getFirst()));
                }
            });
        }
        ArrayList merged = new ArrayList(found.size());
        Iterator it = found.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IntRange r = (IntRange) next;
            IntRange last = (IntRange) CollectionsKt.lastOrNull((List) merged);
            if (last != null && r.getFirst() <= last.getLast() + 1) {
                merged.set(merged.size() - 1, new IntRange(last.getFirst(), Math.max(last.getLast(), r.getLast())));
            } else {
                merged.add(r);
            }
        }
        return merged;
    }

    public final String searchSnippet(String partsJson, String query) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(query, "query");
        String it = StringsKt.trim((CharSequence) query).toString();
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            return INSTANCE.searchSnippet(partsJson, CollectionsKt.listOf(it));
        }
        return null;
    }

    private static final Pair<String, String> searchSnippet$hitLine(List<String> list, String text) {
        String it;
        String term = INSTANCE.firstHit(text, list);
        if (term == null || (it = searchHitLine$default(INSTANCE, text, term, 0, 0, 12, null)) == null) {
            return null;
        }
        return TuplesKt.to(it, term);
    }

    public final String searchSnippet(String partsJson, List<String> terms) {
        JSONObject v;
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(terms, "terms");
        if (StringsKt.startsWith$default(partsJson, WINDOW_MARK, false, 2, (Object) null)) {
            Pair<String, String> pairSearchSnippet$hitLine = searchSnippet$hitLine(terms, StringsKt.removePrefix(partsJson, (CharSequence) WINDOW_MARK));
            if (pairSearchSnippet$hitLine != null) {
                return pairSearchSnippet$hitLine.getFirst();
            }
            return null;
        }
        try {
            JSONArray arr = new JSONArray(partsJson);
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject jSONObjectOptJSONObject = arr.optJSONObject(element$iv$iv$iv);
                if (jSONObjectOptJSONObject != null) {
                    destination$iv$iv.add(jSONObjectOptJSONObject);
                }
            }
            List<JSONObject> parts = (List) destination$iv$iv;
            for (JSONObject p : parts) {
                if (Intrinsics.areEqual(p.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                    ChatRepository.Companion companion = ChatRepository.INSTANCE;
                    String strOptString = p.optString("value");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String t = stripAttachmentMarkers(stripAttachedFiles(companion.stripSystemReminders$app_githubDebug(strOptString)));
                    String shown = InlineHtmlTags.INSTANCE.stripForPreview(t);
                    Pair<String, String> pairSearchSnippet$hitLine2 = searchSnippet$hitLine(terms, shown);
                    if (pairSearchSnippet$hitLine2 == null) {
                        pairSearchSnippet$hitLine2 = searchSnippet$hitLine(terms, t);
                    }
                    if (pairSearchSnippet$hitLine2 != null) {
                        String line = pairSearchSnippet$hitLine2.component1();
                        String term = pairSearchSnippet$hitLine2.component2();
                        return INSTANCE.readable$app_githubDebug(line, term);
                    }
                }
            }
            for (JSONObject p2 : parts) {
                if (Intrinsics.areEqual(p2.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolUse") && (v = p2.optJSONObject("value")) != null) {
                    String input = v.optString("input");
                    Intrinsics.checkNotNull(input);
                    for (String text : CollectionsKt.plus((Collection<? extends String>) toolInputStrings(input), input)) {
                        Intrinsics.checkNotNull(text);
                        Pair<String, String> pairSearchSnippet$hitLine3 = searchSnippet$hitLine(terms, text);
                        if (pairSearchSnippet$hitLine3 != null) {
                            return "🔧 " + v.optString(HintConstants.AUTOFILL_HINT_NAME) + ": " + ((Object) pairSearchSnippet$hitLine3.getFirst());
                        }
                    }
                }
            }
            for (JSONObject p3 : parts) {
                if (Intrinsics.areEqual(p3.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "toolResult")) {
                    JSONObject jSONObjectOptJSONObject2 = p3.optJSONObject("value");
                    String output = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("output") : null;
                    if (output == null) {
                        output = "";
                    }
                    Pair<String, String> pairSearchSnippet$hitLine4 = searchSnippet$hitLine(terms, output);
                    if (pairSearchSnippet$hitLine4 != null) {
                        return "🔧 " + ((Object) pairSearchSnippet$hitLine4.getFirst());
                    }
                }
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public final String readable$app_githubDebug(String line, String query) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(query, "query");
        CharSequence $this$trim$iv$iv = stripInlineMarkdown$app_githubDebug(line);
        int startIndex$iv$iv = 0;
        int endIndex$iv$iv = $this$trim$iv$iv.length() - 1;
        boolean startFound$iv$iv = false;
        while (startIndex$iv$iv <= endIndex$iv$iv) {
            int index$iv$iv = !startFound$iv$iv ? startIndex$iv$iv : endIndex$iv$iv;
            char it = $this$trim$iv$iv.charAt(index$iv$iv);
            char it2 = (it == ' ' || it == '\t') ? (char) 1 : (char) 0;
            if (!startFound$iv$iv) {
                if (it2 == 0) {
                    startFound$iv$iv = true;
                } else {
                    startIndex$iv$iv++;
                }
            } else {
                if (it2 == 0) {
                    break;
                }
                endIndex$iv$iv--;
            }
        }
        String $this$trim$iv = $this$trim$iv$iv.subSequence(startIndex$iv$iv, endIndex$iv$iv + 1).toString();
        return StringsKt.contains((CharSequence) $this$trim$iv, (CharSequence) StringsKt.trim((CharSequence) query).toString(), true) ? $this$trim$iv : line;
    }

    public final String stripInlineMarkdown$app_githubDebug(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        String s = MD_LINE_PREFIX.replace(line, "");
        return MD_EMPHASIS.replace(MD_LINK.replace(s, new Function1() { // from class: com.openminis.app.data.repository.SessionSearch$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionSearch.stripInlineMarkdown$lambda$16((MatchResult) obj);
            }
        }), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stripInlineMarkdown$lambda$16(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    private final String stripAttachedFiles(String text) {
        int start = StringsKt.indexOf$default((CharSequence) text, "<user-attached-files>", 0, false, 6, (Object) null);
        if (start < 0) {
            return text;
        }
        int end = StringsKt.indexOf$default((CharSequence) text, "</user-attached-files>", start, false, 4, (Object) null);
        String strSubstring = text.substring(0, start);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (end < 0) {
            return strSubstring;
        }
        String strSubstring2 = text.substring("</user-attached-files>".length() + end);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + strSubstring2;
    }

    private final String stripAttachmentMarkers(String text) {
        if (!StringsKt.contains$default((CharSequence) text, AbstractJsonLexerKt.BEGIN_LIST, false, 2, (Object) null)) {
            return text;
        }
        String out = text;
        for (Regex re : ATTACHMENT_MARKERS) {
            out = re.replace(out, "");
        }
        return out;
    }
}
