package com.mibot.core.agent;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AttachmentLines.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u000f0\u000eJ\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f0\u000eJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/agent/AttachmentLines;", "", "<init>", "()V", "PREFIX", "", "LINE", "Lkotlin/text/Regex;", "sizeLabel", "bytes", "", "composeBytes", "text", "files", "", "Lkotlin/Pair;", "line", "path", "size", "compose", "parse", "Lcom/mibot/core/agent/AttachmentLines$Parsed;", "words", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachmentLines {
    public static final AttachmentLines INSTANCE = new AttachmentLines();
    private static final Regex LINE = new Regex("^附件:(/workspace/.+)\\((\\d+(?:\\.\\d+)? (?:B|KB|MB))\\)$");
    private static final String PREFIX = "附件:";

    private AttachmentLines() {
    }

    /* JADX INFO: compiled from: AttachmentLines.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J/\u0010\u000f\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/agent/AttachmentLines$Parsed;", "", "files", "", "Lkotlin/Pair;", "", "words", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getFiles", "()Ljava/util/List;", "getWords", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final List<Pair<String, String>> files;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = parsed.files;
            }
            if ((i & 2) != 0) {
                str = parsed.words;
            }
            return parsed.copy(list, str);
        }

        public final List<Pair<String, String>> component1() {
            return this.files;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Parsed copy(List<Pair<String, String>> files, String words) {
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(words, "words");
            return new Parsed(files, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.files, parsed.files) && Intrinsics.areEqual(this.words, parsed.words);
        }

        public int hashCode() {
            return (this.files.hashCode() * 31) + this.words.hashCode();
        }

        public String toString() {
            return "Parsed(files=" + this.files + ", words=" + this.words + ")";
        }

        public Parsed(List<Pair<String, String>> files, String words) {
            Intrinsics.checkNotNullParameter(files, "files");
            Intrinsics.checkNotNullParameter(words, "words");
            this.files = files;
            this.words = words;
        }

        public final List<Pair<String, String>> getFiles() {
            return this.files;
        }

        public final String getWords() {
            return this.words;
        }
    }

    public final String sizeLabel(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        if (bytes < 1048576) {
            return ((((long) 512) + bytes) / ((long) 1024)) + " KB";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String composeBytes(String text, List<Pair<String, Long>> files) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(files, "files");
        List<Pair<String, Long>> $this$map$iv = files;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String path = (String) pair.component1();
            long bytes = ((Number) pair.component2()).longValue();
            destination$iv$iv.add(TuplesKt.to(path, INSTANCE.sizeLabel(bytes)));
        }
        return compose(text, (List) destination$iv$iv);
    }

    public final String line(String path, String size) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(size, "size");
        return PREFIX + path + "(" + size + ")";
    }

    public final String compose(String text, List<Pair<String, String>> files) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(files, "files");
        Iterable $this$filter$iv = CollectionsKt.listOf(text);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (it.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Collection collection = (List) destination$iv$iv;
        List<Pair<String, String>> $this$map$iv = files;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            String p = (String) pair.component1();
            String s = (String) pair.component2();
            destination$iv$iv2.add(INSTANCE.line(p, s));
        }
        return CollectionsKt.joinToString$default(CollectionsKt.plus(collection, destination$iv$iv2), StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final Parsed parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List files = new ArrayList();
        List rest = new ArrayList();
        for (String l : StringsKt.lines(text)) {
            MatchResult m = LINE.matchEntire(StringsKt.trim((CharSequence) l).toString());
            if (m != null) {
                files.add(TuplesKt.to(m.getGroupValues().get(1), m.getGroupValues().get(2)));
            } else {
                rest.add(l);
            }
        }
        return files.isEmpty() ? new Parsed(CollectionsKt.emptyList(), StringsKt.trim((CharSequence) text).toString()) : new Parsed(files, StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(rest, StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
    }

    public final String words(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Parsed it = parse(text);
        return it.getFiles().isEmpty() ? text : it.getWords();
    }
}
