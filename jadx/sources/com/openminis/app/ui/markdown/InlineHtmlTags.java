package com.openminis.app.ui.markdown;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.AppAfterTask;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.compress.compressors.CompressorStreamFactory;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: InlineHtmlTags.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u00046789B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bJ\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ \u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u001e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u000e\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fJ\u001c\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\f2\n\u0010!\u001a\u00060\"j\u0002`#H\u0002J$\u0010$\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0&2\u0006\u0010'\u001a\u00020\u0010J\u0010\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\u0002J\u0016\u0010*\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010.2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010/\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fJ,\u00100\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\n\u0010!\u001a\u00060\"j\u0002`#H\u0002J\u0010\u00103\u001a\u00020\f2\u0006\u00104\u001a\u000205H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/openminis/app/ui/markdown/InlineHtmlTags;", "", "<init>", "()V", "tags", "", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Open;", "MAX_NAME", "", "mayStartTag", "", "text", "", "i", "isAsciiLetter", "c", "", "brLength", "afterBr", "length", "openAt", "closeTagLength", "k", AbstractCircuitBreaker.PROPERTY_NAME, "closeEnd", AppAfterTask.CLOSE, "pairs", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Pairs;", "closeNameAt", "toPlain", "s", "appendPlain", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "protectForHtml", "sink", "", "marker", "escapeHtml", "t", "isEscapedLiteral", "namedEntities", "", "entityAt", "Lkotlin/Pair;", "stripForPreview", "appendPreviewLine", MainScreenWatch.KEY_FROM, "to", "htmlName", "kind", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "Kind", "Open", "Pairs", "LazyPairs", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InlineHtmlTags {
    private static final int MAX_NAME = 6;
    public static final InlineHtmlTags INSTANCE = new InlineHtmlTags();
    private static final List<Open> tags = CollectionsKt.listOf((Object[]) new Open[]{new Open("b", Kind.BOLD, 3), new Open("strong", Kind.BOLD, 8), new Open("i", Kind.ITALIC, 3), new Open("em", Kind.ITALIC, 4), new Open("u", Kind.UNDERLINE, 3), new Open("s", Kind.STRIKE, 3), new Open("del", Kind.STRIKE, 5), new Open("strike", Kind.STRIKE, 8), new Open("code", Kind.CODE, 6), new Open("sub", Kind.SUB, 5), new Open("sup", Kind.SUP, 5)});
    private static final Map<String, String> namedEntities = MapsKt.mapOf(TuplesKt.to("lt", "<"), TuplesKt.to("gt", ">"), TuplesKt.to("amp", "&"), TuplesKt.to("quot", "\""), TuplesKt.to("apos", "'"), TuplesKt.to("nbsp", " "));
    public static final int $stable = 8;

    /* JADX INFO: compiled from: InlineHtmlTags.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Kind.ITALIC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Kind.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Kind.STRIKE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[Kind.CODE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[Kind.SUB.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[Kind.SUP.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private InlineHtmlTags() {
    }

    /* JADX INFO: compiled from: InlineHtmlTags.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "BOLD", "ITALIC", "UNDERLINE", "STRIKE", "CODE", "SUB", "SUP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        BOLD,
        ITALIC,
        UNDERLINE,
        STRIKE,
        CODE,
        SUB,
        SUP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: InlineHtmlTags.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/markdown/InlineHtmlTags$Open;", "", HintConstants.AUTOFILL_HINT_NAME, "", "kind", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "length", "", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;I)V", "getName", "()Ljava/lang/String;", "getKind", "()Lcom/openminis/app/ui/markdown/InlineHtmlTags$Kind;", "getLength", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Open {
        public static final int $stable = 0;
        private final Kind kind;
        private final int length;
        private final String name;

        public static /* synthetic */ Open copy$default(Open open, String str, Kind kind, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = open.name;
            }
            if ((i2 & 2) != 0) {
                kind = open.kind;
            }
            if ((i2 & 4) != 0) {
                i = open.length;
            }
            return open.copy(str, kind, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLength() {
            return this.length;
        }

        public final Open copy(String name, Kind kind, int length) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Open(name, kind, length);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Open)) {
                return false;
            }
            Open open = (Open) other;
            return Intrinsics.areEqual(this.name, open.name) && this.kind == open.kind && this.length == open.length;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.kind.hashCode()) * 31) + Integer.hashCode(this.length);
        }

        public String toString() {
            return "Open(name=" + this.name + ", kind=" + this.kind + ", length=" + this.length + ")";
        }

        public Open(String name, Kind kind, int length) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.name = name;
            this.kind = kind;
            this.length = length;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public final int getLength() {
            return this.length;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    public final boolean mayStartTag(String text, int i) {
        char it;
        Intrinsics.checkNotNullParameter(text, "text");
        if (i + 1 >= text.length()) {
            return false;
        }
        char it2 = text.charAt(i + 1);
        if ('a' <= it2 && it2 < '{') {
            it = 1;
        } else {
            if ('A' <= it2 && it2 < '[') {
                it = 1;
            } else {
                it = 0;
            }
        }
        return it != 0;
    }

    private final boolean isAsciiLetter(char c) {
        if ('a' <= c && c < '{') {
            return true;
        }
        return 'A' <= c && c < '[';
    }

    public final int brLength(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.charAt(i) != '<' || !StringsKt.regionMatches(text, i + 1, CompressorStreamFactory.BROTLI, 0, 2, true)) {
            return 0;
        }
        int j = i + 3;
        while (j < text.length() && text.charAt(j) == ' ') {
            j++;
        }
        if (j < text.length() && text.charAt(j) == '/') {
            j++;
        }
        if (j >= text.length() || text.charAt(j) != '>') {
            return 0;
        }
        return (j + 1) - i;
    }

    public final int afterBr(String text, int i, int length) {
        Intrinsics.checkNotNullParameter(text, "text");
        int end = i + length;
        return (end >= text.length() || text.charAt(end) != '\n') ? end : end + 1;
    }

    public final Open openAt(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.charAt(i) != '<') {
            return null;
        }
        int j = i + 1;
        while (j < text.length() && (j - i) - 1 <= 6 && isAsciiLetter(text.charAt(j))) {
            j++;
        }
        int len = (j - i) - 1;
        if (len == 0 || len > 6) {
            return null;
        }
        while (j < text.length() && text.charAt(j) == ' ') {
            j++;
        }
        if (j >= text.length() || text.charAt(j) != '>') {
            return null;
        }
        for (Open t : tags) {
            if (t.getName().length() == len && StringsKt.regionMatches(text, i + 1, t.getName(), 0, len, true)) {
                int length = (j + 1) - i;
                return length == t.getLength() ? t : Open.copy$default(t, null, null, length, 3, null);
            }
        }
        return null;
    }

    private final int closeTagLength(String text, int k, Open open) {
        if (text.charAt(k) != '<' || k + 1 >= text.length() || text.charAt(k + 1) != '/' || !StringsKt.regionMatches(text, k + 2, open.getName(), 0, open.getName().length(), true)) {
            return 0;
        }
        int j = k + 2 + open.getName().length();
        while (j < text.length() && text.charAt(j) == ' ') {
            j++;
        }
        if (j >= text.length() || text.charAt(j) != '>') {
            return 0;
        }
        return (j + 1) - k;
    }

    public final int closeEnd(String text, int close, Open open) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(open, "open");
        return closeTagLength(text, close, open) + close;
    }

    /* JADX INFO: compiled from: InlineHtmlTags.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B-\b\u0000\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004R*\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/markdown/InlineHtmlTags$Pairs;", "", "closes", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/HashMap;)V", "closeOf", AbstractCircuitBreaker.PROPERTY_NAME, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Pairs {
        public static final int $stable = 8;
        private final HashMap<Integer, Integer> closes;

        public Pairs(HashMap<Integer, Integer> closes) {
            Intrinsics.checkNotNullParameter(closes, "closes");
            this.closes = closes;
        }

        public final int closeOf(int open) {
            Integer num = this.closes.get(Integer.valueOf(open));
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    public final Pairs pairs(String text) {
        Open open;
        Object answer$iv;
        ArrayDeque arrayDeque;
        Integer num;
        Intrinsics.checkNotNullParameter(text, "text");
        HashMap closes = new HashMap();
        HashMap stacks = new HashMap();
        int k = 0;
        while (k < text.length()) {
            char c = text.charAt(k);
            if (c == '\n') {
                stacks.clear();
            } else if (c == '`') {
                int end = StringsKt.indexOf$default((CharSequence) text, '`', k + 1, false, 4, (Object) null);
                int nl = StringsKt.indexOf$default((CharSequence) text, '\n', k + 1, false, 4, (Object) null);
                if (end != -1 && (nl == -1 || end < nl)) {
                    k = end + 1;
                }
            } else if (c == '<' && k + 1 < text.length() && text.charAt(k + 1) == '/') {
                String name = closeNameAt(text, k);
                if (name != null && (arrayDeque = (ArrayDeque) stacks.get(name)) != null && (num = (Integer) arrayDeque.removeLastOrNull()) != null) {
                    int it = num.intValue();
                    closes.put(Integer.valueOf(it), Integer.valueOf(k));
                }
            } else if (c == '<' && (open = openAt(text, k)) != null) {
                HashMap $this$getOrPut$iv = stacks;
                String name2 = open.getName();
                Object value$iv = $this$getOrPut$iv.get(name2);
                if (value$iv == null) {
                    answer$iv = new ArrayDeque();
                    $this$getOrPut$iv.put(name2, answer$iv);
                } else {
                    answer$iv = value$iv;
                }
                ((ArrayDeque) answer$iv).addLast(Integer.valueOf(k));
                k += open.getLength();
            }
            k++;
        }
        return new Pairs(closes);
    }

    private final String closeNameAt(String text, int k) {
        Object element$iv;
        Open it;
        int j = k + 2;
        while (true) {
            if (j < text.length() && (j - k) - 2 <= 6) {
                if (!isAsciiLetter(text.charAt(j))) {
                    break;
                }
                j++;
            } else {
                break;
            }
        }
        int len = (j - k) - 2;
        if (len != 0 && len <= 6) {
            int j2 = j;
            while (j2 < j && text.charAt(j2) == ' ') {
                j2++;
            }
            if (j2 >= text.length() || text.charAt(j2) != '>') {
                return null;
            }
            Iterable $this$firstOrNull$iv = tags;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (Open) element$iv;
            } while (!(it.getName().length() == len && StringsKt.regionMatches(text, k + 2, it.getName(), 0, len, true)));
            Open open = (Open) element$iv;
            if (open != null) {
                return open.getName();
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: compiled from: InlineHtmlTags.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/markdown/InlineHtmlTags$LazyPairs;", "", "text", "", "<init>", "(Ljava/lang/String;)V", "pairs", "Lcom/openminis/app/ui/markdown/InlineHtmlTags$Pairs;", "closeOf", "", AbstractCircuitBreaker.PROPERTY_NAME, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LazyPairs {
        public static final int $stable = 8;
        private Pairs pairs;
        private final String text;

        public LazyPairs(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final int closeOf(int open) {
            Pairs it = this.pairs;
            if (it == null) {
                it = InlineHtmlTags.INSTANCE.pairs(this.text);
                this.pairs = it;
            }
            return it.closeOf(open);
        }
    }

    public final String toPlain(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (!StringsKt.contains$default((CharSequence) s, Typography.less, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) s, Typography.amp, false, 2, (Object) null)) {
            return s;
        }
        StringBuilder out = new StringBuilder(s.length());
        appendPlain(s, out);
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void appendPlain(String s, StringBuilder out) {
        Pairs pairs;
        Pair<String, Integer> pairEntityAt;
        Pairs pairs2 = null;
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '`') {
                int end = StringsKt.indexOf$default((CharSequence) s, '`', i + 1, false, 4, (Object) null);
                int nl = StringsKt.indexOf$default((CharSequence) s, '\n', i + 1, false, 4, (Object) null);
                if (end != -1 && (nl == -1 || end < nl)) {
                    out.append((CharSequence) s, i, end + 1);
                    i = end + 1;
                }
            }
            if (isEscapedLiteral(s, i)) {
                out.append(s.charAt(i + 1));
                i += 2;
            } else if (c != '&' || (pairEntityAt = entityAt(s, i)) == null) {
                if (c == '<' && mayStartTag(s, i)) {
                    int br = brLength(s, i);
                    if (br > 0) {
                        if (i + br < s.length()) {
                            out.append('\n');
                        }
                        i = afterBr(s, i, br);
                    } else {
                        Open open = openAt(s, i);
                        if (open != null) {
                            if (pairs2 == null) {
                                Pairs it = pairs(s);
                                pairs = it;
                                pairs2 = it;
                            } else {
                                pairs = pairs2;
                            }
                            int close = pairs2.closeOf(i);
                            if (close == -1) {
                                pairs2 = pairs;
                            } else {
                                String strSubstring = s.substring(open.getLength() + i, close);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                appendPlain(strSubstring, out);
                                i = closeEnd(s, close, open);
                                pairs2 = pairs;
                            }
                        }
                    }
                }
                out.append(c);
                i++;
            } else {
                out.append(pairEntityAt.getFirst());
                i += pairEntityAt.getSecond().intValue();
            }
        }
    }

    public final String protectForHtml(String s, List<String> sink, char marker) {
        Pair<String, Integer> pairEntityAt;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(sink, "sink");
        char c = Typography.less;
        boolean zContains$default = StringsKt.contains$default((CharSequence) s, Typography.less, false, 2, (Object) null);
        char c2 = Typography.amp;
        if (!zContains$default && !StringsKt.contains$default((CharSequence) s, Typography.amp, false, 2, (Object) null)) {
            return s;
        }
        Pairs pairs = pairs(s);
        StringBuilder out = new StringBuilder(s.length());
        ArrayDeque open = new ArrayDeque();
        int i = 0;
        while (i < s.length()) {
            Pair top = (Pair) open.lastOrNull();
            if (top != null && ((Number) top.getFirst()).intValue() == i) {
                open.removeLast();
                protectForHtml$token(sink, out, marker, (String) top.getSecond());
                i = StringsKt.indexOf$default((CharSequence) s, '>', i, false, 4, (Object) null) + 1;
            } else if (isEscapedLiteral(s, i)) {
                protectForHtml$token(sink, out, marker, escapeHtml(String.valueOf(s.charAt(i + 1))));
                i += 2;
            } else if (s.charAt(i) != c2 || (pairEntityAt = entityAt(s, i)) == null) {
                if (s.charAt(i) == c && mayStartTag(s, i)) {
                    int br = brLength(s, i);
                    if (br > 0) {
                        protectForHtml$token(sink, out, marker, "<br/>");
                        i += br;
                    } else {
                        Open tag = openAt(s, i);
                        int close = tag != null ? pairs.closeOf(i) : -1;
                        if (tag != null && close != -1 && (top == null || close < ((Number) top.getFirst()).intValue())) {
                            String name = htmlName(tag.getKind());
                            protectForHtml$token(sink, out, marker, "<" + name + ">");
                            open.addLast(TuplesKt.to(Integer.valueOf(close), "</" + name + ">"));
                            i += tag.getLength();
                            c = Typography.less;
                            c2 = Typography.amp;
                        }
                    }
                }
                out.append(s.charAt(i));
                i++;
                c = Typography.less;
                c2 = Typography.amp;
            } else {
                protectForHtml$token(sink, out, marker, escapeHtml(pairEntityAt.getFirst()));
                i += pairEntityAt.getSecond().intValue();
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static final void protectForHtml$token(List<String> list, StringBuilder out, char $marker, String html) {
        list.add(html);
        out.append($marker).append(list.size() - 1).append($marker);
    }

    private final String escapeHtml(String t) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(t, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null);
    }

    public final boolean isEscapedLiteral(String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text.charAt(i) == '\\' && i + 1 < text.length() && (text.charAt(i + 1) == '<' || text.charAt(i + 1) == '&');
    }

    public final Pair<String, Integer> entityAt(String text, int i) {
        int semi;
        String str;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.charAt(i) == '&' && (semi = StringsKt.indexOf$default((CharSequence) text, ';', i + 1, false, 4, (Object) null)) != -1) {
            if (semi - i <= 10) {
                if (i + 1 < semi && text.charAt(i + 1) == '#') {
                    boolean z = false;
                    boolean hex = i + 2 < semi && (text.charAt(i + 2) == 'x' || text.charAt(i + 2) == 'X');
                    String digits = text.substring(hex ? i + 3 : i + 2, semi);
                    Intrinsics.checkNotNullExpressionValue(digits, "substring(...)");
                    if (!(digits.length() == 0)) {
                        if (digits.length() <= (hex ? 6 : 7)) {
                            Integer intOrNull = StringsKt.toIntOrNull(digits, hex ? 16 : 10);
                            if (intOrNull == null) {
                                return null;
                            }
                            int cp = intOrNull.intValue();
                            if (1 <= cp && cp < 1114112) {
                                if (!(55296 <= cp && cp < 57344)) {
                                    z = true;
                                }
                            }
                            boolean valid = z;
                            if (valid) {
                                char[] chars = Character.toChars(cp);
                                Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
                                str = new String(chars);
                            } else {
                                str = "�";
                            }
                            return TuplesKt.to(str, Integer.valueOf((semi + 1) - i));
                        }
                    }
                    return null;
                }
                Map<String, String> map = namedEntities;
                String strSubstring = text.substring(i + 1, semi);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String decoded = map.get(strSubstring);
                if (decoded == null) {
                    return null;
                }
                return TuplesKt.to(decoded, Integer.valueOf((semi + 1) - i));
            }
        }
        return null;
    }

    public final String stripForPreview(String text) {
        boolean blank;
        int r;
        boolean code;
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.indexOf$default((CharSequence) text, Typography.less, 0, false, 6, (Object) null) < 0 && StringsKt.indexOf$default((CharSequence) text, Typography.amp, 0, false, 6, (Object) null) < 0) {
            return text;
        }
        StringBuilder out = new StringBuilder(text.length());
        char fenceChar = ' ';
        int fenceLen = 0;
        boolean prevBlank = true;
        boolean indented = false;
        int start = 0;
        while (true) {
            int it = StringsKt.indexOf$default((CharSequence) text, '\n', start, false, 4, (Object) null);
            if (it < 0) {
                it = text.length();
            }
            int lead = start;
            while (lead < it && text.charAt(lead) == ' ') {
                lead++;
            }
            Iterable $this$all$iv = RangesKt.until(lead, it);
            boolean z = false;
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it2 = $this$all$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        int element$iv = ((IntIterator) it2).nextInt();
                        if (!CharsKt.isWhitespace(text.charAt(element$iv))) {
                            blank = false;
                            break;
                        }
                    } else {
                        blank = true;
                        break;
                    }
                }
            } else {
                blank = true;
            }
            if (lead - start <= 3 && lead < it && (text.charAt(lead) == '`' || text.charAt(lead) == '~')) {
                int r2 = lead;
                while (r2 < it && text.charAt(r2) == text.charAt(lead)) {
                    r2++;
                }
                r = r2 - lead;
            } else {
                r = 0;
            }
            if (fenceLen > 0) {
                code = true;
                if (r >= fenceLen && text.charAt(lead) == fenceChar) {
                    fenceLen = 0;
                }
            } else if (r >= 3) {
                code = true;
                fenceChar = text.charAt(lead);
                fenceLen = r;
            } else if (!blank && ((lead - start >= 4 || (it > start && text.charAt(start) == '\t')) && (prevBlank || indented))) {
                code = true;
                indented = true;
            } else {
                if (blank && indented) {
                    z = true;
                }
                code = z;
                if (!blank) {
                    indented = false;
                }
            }
            if (code) {
                out.append((CharSequence) text, start, it);
            } else {
                appendPreviewLine(text, start, it, out);
            }
            prevBlank = blank;
            if (it < text.length()) {
                out.append('\n');
                start = it + 1;
            } else {
                String string = out.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
    }

    private final void appendPreviewLine(String text, int from, int to, StringBuilder out) {
        int tag;
        int i = from;
        while (i < to) {
            char c = text.charAt(i);
            if (c == '`') {
                int r = i;
                while (r < to && text.charAt(r) == '`') {
                    r++;
                }
                int n = r - i;
                int k = r;
                int close = -1;
                while (k < to) {
                    if (text.charAt(k) == '`') {
                        int e = k;
                        while (e < to && text.charAt(e) == '`') {
                            e++;
                        }
                        if (e - k == n) {
                            close = e;
                            break;
                        }
                        k = e;
                    } else {
                        k++;
                    }
                }
                int end = close == -1 ? r : close;
                out.append((CharSequence) text, i, end);
                i = end;
            } else if (isEscapedLiteral(text, i)) {
                out.append(text.charAt(i + 1));
                i += 2;
            } else if (c == '&') {
                Pair<String, Integer> pairEntityAt = entityAt(text, i);
                if (pairEntityAt != null && pairEntityAt.getSecond().intValue() + i <= to) {
                    out.append(pairEntityAt.getFirst());
                    i += pairEntityAt.getSecond().intValue();
                } else {
                    out.append(c);
                    i++;
                }
            } else if (c == '<' && mayStartTag(text, i)) {
                int br = brLength(text, i);
                if (br > 0) {
                    tag = br;
                } else {
                    Open openOpenAt = openAt(text, i);
                    tag = openOpenAt != null ? openOpenAt.getLength() : 0;
                }
                if (br > 0) {
                    out.append(' ');
                }
                if (tag <= 0 || i + tag > to) {
                    out.append(c);
                    i++;
                } else {
                    i += tag;
                }
            } else if (c == '<' && i + 1 < to && text.charAt(i + 1) == '/' && closeNameAt(text, i) != null) {
                i = StringsKt.indexOf$default((CharSequence) text, '>', i, false, 4, (Object) null) + 1;
            } else {
                out.append(c);
                i++;
            }
        }
    }

    private final String htmlName(Kind kind) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return "strong";
            case 2:
                return "em";
            case 3:
                return "u";
            case 4:
                return "del";
            case 5:
                return "code";
            case 6:
                return "sub";
            case 7:
                return "sup";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
