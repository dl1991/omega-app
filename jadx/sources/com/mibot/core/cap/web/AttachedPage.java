package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AttachedPage.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u0005J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/web/AttachedPage;", "", "<init>", "()V", "HEADER", "", "END", "TITLE", "URL", "SELECTED", "SELECTED_LINE", "MAX_TITLE", "", "MAX_SELECTION", "MAX_URL", "compose", "page", "Lcom/mibot/core/cap/web/AttachedPage$Page;", "words", "parse", "Lcom/mibot/core/cap/web/AttachedPage$Parsed;", "text", "has", "", "clip", "selection", "oneLine", "s", "Page", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AttachedPage {
    public static final String END = "[End of page]";
    public static final String HEADER = "[Web page I'm viewing in Omega's browser. It is attached to this task as your current web tab.]";
    public static final AttachedPage INSTANCE = new AttachedPage();
    public static final int MAX_SELECTION = 2000;
    public static final int MAX_TITLE = 200;
    public static final int MAX_URL = 1000;
    private static final String SELECTED = "Selected text:";
    private static final String SELECTED_LINE = "| ";
    private static final String TITLE = "Title: ";
    private static final String URL = "URL: ";

    private AttachedPage() {
    }

    /* JADX INFO: compiled from: AttachedPage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/cap/web/AttachedPage$Page;", "", ImagesContract.URL, "", ChatSearchUnits.TITLE, "selection", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getSelection", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Page {
        private final String selection;
        private final String title;
        private final String url;

        public static /* synthetic */ Page copy$default(Page page, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = page.url;
            }
            if ((i & 2) != 0) {
                str2 = page.title;
            }
            if ((i & 4) != 0) {
                str3 = page.selection;
            }
            return page.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSelection() {
            return this.selection;
        }

        public final Page copy(String url, String title, String selection) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Page(url, title, selection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Page)) {
                return false;
            }
            Page page = (Page) other;
            return Intrinsics.areEqual(this.url, page.url) && Intrinsics.areEqual(this.title, page.title) && Intrinsics.areEqual(this.selection, page.selection);
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + (this.selection == null ? 0 : this.selection.hashCode());
        }

        public String toString() {
            return "Page(url=" + this.url + ", title=" + this.title + ", selection=" + this.selection + ")";
        }

        public Page(String url, String title, String selection) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            this.url = url;
            this.title = title;
            this.selection = selection;
        }

        public /* synthetic */ Page(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        public final String getSelection() {
            return this.selection;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: AttachedPage.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/cap/web/AttachedPage$Parsed;", "", "page", "Lcom/mibot/core/cap/web/AttachedPage$Page;", "words", "", "<init>", "(Lcom/mibot/core/cap/web/AttachedPage$Page;Ljava/lang/String;)V", "getPage", "()Lcom/mibot/core/cap/web/AttachedPage$Page;", "getWords", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final Page page;
        private final String words;

        public static /* synthetic */ Parsed copy$default(Parsed parsed, Page page, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                page = parsed.page;
            }
            if ((i & 2) != 0) {
                str = parsed.words;
            }
            return parsed.copy(page, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Page getPage() {
            return this.page;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Parsed copy(Page page, String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            return new Parsed(page, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.page, parsed.page) && Intrinsics.areEqual(this.words, parsed.words);
        }

        public int hashCode() {
            return ((this.page == null ? 0 : this.page.hashCode()) * 31) + this.words.hashCode();
        }

        public String toString() {
            return "Parsed(page=" + this.page + ", words=" + this.words + ")";
        }

        public Parsed(Page page, String words) {
            Intrinsics.checkNotNullParameter(words, "words");
            this.page = page;
            this.words = words;
        }

        public final Page getPage() {
            return this.page;
        }

        public final String getWords() {
            return this.words;
        }
    }

    public final String compose(Page page, String words) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(words, "words");
        List lines = CollectionsKt.mutableListOf(HEADER);
        String it = StringsKt.take(oneLine(page.getTitle()), 200);
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            lines.add(TITLE + it);
        }
        lines.add(URL + StringsKt.take(oneLine(page.getUrl()), 1000));
        String sel = clip(page.getSelection());
        if (sel != null) {
            lines.add(SELECTED);
            Iterable $this$forEach$iv = StringsKt.lines(sel);
            for (Object element$iv : $this$forEach$iv) {
                lines.add(SELECTED_LINE + ((String) element$iv));
            }
        }
        lines.add(END);
        String block = CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
        String w = StringsKt.trim((CharSequence) words).toString();
        return w.length() == 0 ? block : block + "\n\n" + w;
    }

    public final Parsed parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> listLines = StringsKt.lines(text);
        String str = (String) CollectionsKt.firstOrNull((List) listLines);
        String str2 = null;
        if (!Intrinsics.areEqual(str != null ? StringsKt.trim((CharSequence) str).toString() : null, HEADER)) {
            return new Parsed(null, text);
        }
        int index$iv = 0;
        Iterator<String> it = listLines.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                String it2 = (String) item$iv;
                if (Intrinsics.areEqual(StringsKt.trim((CharSequence) it2).toString(), END)) {
                    break;
                }
                index$iv++;
            } else {
                index$iv = -1;
                break;
            }
        }
        int end = index$iv;
        if (end < 0) {
            return new Parsed(null, text);
        }
        String title = "";
        String url = "";
        List selected = new ArrayList();
        boolean inSelection = false;
        for (String l : listLines.subList(1, end)) {
            if (inSelection && StringsKt.startsWith$default(l, StringsKt.trimEnd((CharSequence) SELECTED_LINE).toString(), false, 2, (Object) null)) {
                selected.add(StringsKt.removePrefix(StringsKt.removePrefix(l, (CharSequence) StringsKt.trimEnd((CharSequence) SELECTED_LINE).toString()), (CharSequence) StringUtils.SPACE));
            } else if (!StringsKt.startsWith$default(l, TITLE, false, 2, (Object) null)) {
                if (StringsKt.startsWith$default(l, URL, false, 2, (Object) null)) {
                    url = StringsKt.removePrefix(l, (CharSequence) URL);
                } else if (Intrinsics.areEqual(StringsKt.trim((CharSequence) l).toString(), SELECTED)) {
                    inSelection = true;
                }
            } else {
                title = StringsKt.removePrefix(l, (CharSequence) TITLE);
            }
        }
        String string = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(selected, StringUtils.LF, null, null, 0, null, null, 62, null)).toString();
        if (!(string.length() == 0)) {
            str2 = string;
        }
        String selection = str2;
        return new Parsed(new Page(StringsKt.trim((CharSequence) url).toString(), StringsKt.trim((CharSequence) title).toString(), selection), StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(CollectionsKt.drop(listLines, end + 1), StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
    }

    public final String words(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return parse(text).getWords();
    }

    public final boolean has(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(text));
        return Intrinsics.areEqual(str != null ? StringsKt.trim((CharSequence) str).toString() : null, HEADER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence clip$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trimEnd((CharSequence) it).toString();
    }

    public final String clip(String selection) {
        List<String> listLines;
        String strJoinToString$default;
        String p0;
        if (selection != null && (listLines = StringsKt.lines(selection)) != null && (strJoinToString$default = CollectionsKt.joinToString$default(listLines, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.web.AttachedPage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AttachedPage.clip$lambda$5((String) obj);
            }
        }, 30, null)) != null && (p0 = StringsKt.trim((CharSequence) strJoinToString$default).toString()) != null) {
            if (!(p0.length() > 0)) {
                p0 = null;
            }
            if (p0 != null) {
                String t = p0;
                String cut = t.length() <= 2000 ? t : StringsKt.trimEnd((CharSequence) StringsKt.take(t, 2000)).toString() + ToolTextTail.ELLIPSIS;
                return StringsKt.replace$default(cut, END, "[End]", false, 4, (Object) null);
            }
        }
        return null;
    }

    private final String oneLine(String s) {
        return StringsKt.trim((CharSequence) new Regex("\\s+").replace(s, StringUtils.SPACE)).toString();
    }
}
