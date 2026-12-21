package com.openminis.app.ui.chat.search;

import com.google.android.gms.actions.SearchIntents;
import com.mibot.cap.phone.setup.RootControl;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatSearchEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\rJ\u001e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\rR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchMatcher;", "", "<init>", "()V", "normalizedQuery", "", "raw", "isInvisible", "", "c", "", "foldCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "FOLD_CACHE_MAX", "foldCodePoint", "cp", "fold", "Lcom/openminis/app/ui/chat/search/ChatSearchMatcher$Folded;", "text", "foldQuery", SearchIntents.EXTRA_QUERY, "ranges", "", "Lkotlin/ranges/IntRange;", "limit", "count", "Folded", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchMatcher {
    private static final int FOLD_CACHE_MAX = 16384;
    public static final ChatSearchMatcher INSTANCE = new ChatSearchMatcher();
    private static final ConcurrentHashMap<Integer, String> foldCache = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    private ChatSearchMatcher() {
    }

    public final String normalizedQuery(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return StringsKt.trim((CharSequence) raw).toString();
    }

    public final boolean isInvisible(char c) {
        return c == 8203 || c == 8202 || c == 8198 || c == 65532 || c == 65279;
    }

    /* JADX INFO: compiled from: ChatSearchEngine.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/search/ChatSearchMatcher$Folded;", "", "text", "", RootControl.KEY_START, "", "end", "<init>", "(Ljava/lang/String;[I[I)V", "getText", "()Ljava/lang/String;", "getStart", "()[I", "getEnd", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Folded {
        private final int[] end;
        private final int[] start;
        private final String text;

        public Folded(String text, int[] start, int[] end) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(start, "start");
            Intrinsics.checkNotNullParameter(end, "end");
            this.text = text;
            this.start = start;
            this.end = end;
        }

        public final int[] getEnd() {
            return this.end;
        }

        public final int[] getStart() {
            return this.start;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final String foldCodePoint(int cp) {
        String it = foldCache.get(Integer.valueOf(cp));
        if (it != null) {
            return it;
        }
        char[] chars = Character.toChars(cp);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        String nfd = Normalizer.normalize(new String(chars), Normalizer.Form.NFD);
        StringBuilder base = new StringBuilder(nfd.length());
        int k = 0;
        while (k < nfd.length()) {
            Intrinsics.checkNotNull(nfd);
            int q = nfd.codePointAt(k);
            if (Character.getType(q) != 6) {
                base.appendCodePoint(q);
            }
            k += Character.charCount(q);
        }
        String string = base.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String folded = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(folded, "toLowerCase(...)");
        if (foldCache.size() < 16384) {
            foldCache.put(Integer.valueOf(cp), folded);
        }
        return folded;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, int[]] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, int[]] */
    private final Folded fold(String text) {
        StringBuilder out = new StringBuilder(text.length());
        Ref.ObjectRef starts = new Ref.ObjectRef();
        starts.element = new int[RangesKt.coerceAtLeast(text.length(), 1)];
        Ref.ObjectRef ends = new Ref.ObjectRef();
        ends.element = new int[((int[]) starts.element).length];
        Ref.IntRef count = new Ref.IntRef();
        int i = 0;
        while (i < text.length()) {
            int cp = text.codePointAt(i);
            int n = Character.charCount(cp);
            char c0 = text.charAt(i);
            if (n == 1 && isInvisible(c0)) {
                i += n;
            } else {
                int i2 = 0;
                if (cp < 128) {
                    if ('A' <= c0 && c0 < '[') {
                        i2 = 1;
                    }
                    out.append(i2 != 0 ? (char) (c0 + ' ') : c0);
                    fold$push(count, starts, ends, i, i + n);
                } else {
                    String strFoldCodePoint = foldCodePoint(cp);
                    int length = strFoldCodePoint.length();
                    while (i2 < length) {
                        char ch = strFoldCodePoint.charAt(i2);
                        out.append(ch);
                        fold$push(count, starts, ends, i, i + n);
                        i2++;
                    }
                }
                i += n;
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int[] iArrCopyOf = Arrays.copyOf((int[]) starts.element, count.element);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        int[] iArrCopyOf2 = Arrays.copyOf((int[]) ends.element, count.element);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(...)");
        return new Folded(string, iArrCopyOf, iArrCopyOf2);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, int[], java.lang.Object] */
    private static final void fold$push(Ref.IntRef count, Ref.ObjectRef<int[]> objectRef, Ref.ObjectRef<int[]> objectRef2, int start, int end) {
        if (count.element == objectRef.element.length) {
            ?? CopyOf = Arrays.copyOf(objectRef.element, count.element * 2);
            Intrinsics.checkNotNullExpressionValue(CopyOf, "copyOf(...)");
            objectRef.element = CopyOf;
            ?? CopyOf2 = Arrays.copyOf(objectRef2.element, count.element * 2);
            Intrinsics.checkNotNullExpressionValue(CopyOf2, "copyOf(...)");
            objectRef2.element = CopyOf2;
        }
        objectRef.element[count.element] = start;
        objectRef2.element[count.element] = end;
        count.element++;
    }

    public final String foldQuery(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return fold(query).getText();
    }

    public static /* synthetic */ List ranges$default(ChatSearchMatcher chatSearchMatcher, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = Integer.MAX_VALUE;
        }
        return chatSearchMatcher.ranges(str, str2, i);
    }

    public final List<IntRange> ranges(String query, String text, int limit) {
        int at;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!(query.length() == 0)) {
            if (!(text.length() == 0) && limit > 0) {
                String q = foldQuery(query);
                if (q.length() == 0) {
                    return CollectionsKt.emptyList();
                }
                Folded f = fold(text);
                ArrayList out = new ArrayList();
                int from = 0;
                while (from <= f.getText().length() - q.length() && (at = StringsKt.indexOf$default((CharSequence) f.getText(), q, from, false, 4, (Object) null)) >= 0) {
                    out.add(RangesKt.until(f.getStart()[at], f.getEnd()[(q.length() + at) - 1]));
                    if (out.size() >= limit) {
                        break;
                    }
                    from = at + q.length();
                }
                return out;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final int count(String query, String text, int limit) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(text, "text");
        return ranges(query, text, limit).size();
    }
}
