package com.mibot.core.userscreen;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolGroups;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: UserScreenMessage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/userscreen/UserScreenMessage;", "", "<init>", "()V", "LINE", "Lkotlin/text/Regex;", "line", "", "id", "compose", "words", "parse", "Lcom/mibot/core/userscreen/UserScreenMessage$Parsed;", "text", "has", "", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserScreenMessage {
    public static final UserScreenMessage INSTANCE = new UserScreenMessage();
    private static final Regex LINE = new Regex("^\\[\\[screen:([A-Za-z0-9_-]{1,64})]]$");

    private UserScreenMessage() {
    }

    /* JADX INFO: compiled from: UserScreenMessage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J#\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/userscreen/UserScreenMessage$Parsed;", "", ToolGroups.SCREENS, "", "", "words", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getScreens", "()Ljava/util/List;", "getWords", "()Ljava/lang/String;", "hasScreen", "", "getHasScreen", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Parsed {
        private final List<String> screens;
        private final String words;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Parsed copy$default(Parsed parsed, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = parsed.screens;
            }
            if ((i & 2) != 0) {
                str = parsed.words;
            }
            return parsed.copy(list, str);
        }

        public final List<String> component1() {
            return this.screens;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWords() {
            return this.words;
        }

        public final Parsed copy(List<String> screens, String words) {
            Intrinsics.checkNotNullParameter(screens, "screens");
            Intrinsics.checkNotNullParameter(words, "words");
            return new Parsed(screens, words);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Parsed)) {
                return false;
            }
            Parsed parsed = (Parsed) other;
            return Intrinsics.areEqual(this.screens, parsed.screens) && Intrinsics.areEqual(this.words, parsed.words);
        }

        public int hashCode() {
            return (this.screens.hashCode() * 31) + this.words.hashCode();
        }

        public String toString() {
            return "Parsed(screens=" + this.screens + ", words=" + this.words + ")";
        }

        public Parsed(List<String> screens, String words) {
            Intrinsics.checkNotNullParameter(screens, "screens");
            Intrinsics.checkNotNullParameter(words, "words");
            this.screens = screens;
            this.words = words;
        }

        public final List<String> getScreens() {
            return this.screens;
        }

        public final String getWords() {
            return this.words;
        }

        public final boolean getHasScreen() {
            return !this.screens.isEmpty();
        }
    }

    public final String line(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (LINE.matches("[[screen:" + id + "]]")) {
            return "[[screen:" + id + "]]";
        }
        throw new IllegalArgumentException("bad screen id".toString());
    }

    public final String compose(String id, String words) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(words, "words");
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{line(id), StringsKt.trim((CharSequence) words).toString()});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String p0 = (String) element$iv$iv;
            if (p0.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    public final Parsed parse(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        List screens = new ArrayList();
        List rest = new ArrayList();
        for (String l : StringsKt.lines(text)) {
            MatchResult m = LINE.matchEntire(StringsKt.trim((CharSequence) l).toString());
            if (m != null) {
                screens.add(m.getGroupValues().get(1));
            } else {
                rest.add(l);
            }
        }
        return new Parsed(screens, StringsKt.trim((CharSequence) (screens.isEmpty() ? text : CollectionsKt.joinToString$default(rest, StringUtils.LF, null, null, 0, null, null, 62, null))).toString());
    }

    public final boolean has(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        for (Object element$iv : StringsKt.lineSequence(text)) {
            String it = (String) element$iv;
            if (LINE.matches(StringsKt.trim((CharSequence) it).toString())) {
                return true;
            }
        }
        return false;
    }
}
