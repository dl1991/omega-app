package com.openminis.app.ui.chat.share;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareMarkdownChunker;", "", "<init>", "()V", "split", "", "Lcom/openminis/app/ui/chat/share/ChatShareMarkdownChunker$Chunk;", "markdown", "", "fenceMarker", "lead", "isSeparator", "", "line", "Chunk", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatShareMarkdownChunker {
    public static final int $stable = 0;
    public static final ChatShareMarkdownChunker INSTANCE = new ChatShareMarkdownChunker();

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareMarkdownChunker$Chunk;", "", "text", "", "isTable", "", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Chunk {
        public static final int $stable = 0;
        private final boolean isTable;
        private final String text;

        public static /* synthetic */ Chunk copy$default(Chunk chunk, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chunk.text;
            }
            if ((i & 2) != 0) {
                z = chunk.isTable;
            }
            return chunk.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsTable() {
            return this.isTable;
        }

        public final Chunk copy(String text, boolean isTable) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Chunk(text, isTable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chunk)) {
                return false;
            }
            Chunk chunk = (Chunk) other;
            return Intrinsics.areEqual(this.text, chunk.text) && this.isTable == chunk.isTable;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + Boolean.hashCode(this.isTable);
        }

        public String toString() {
            return "Chunk(text=" + this.text + ", isTable=" + this.isTable + ")";
        }

        public Chunk(String text, boolean isTable) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.isTable = isTable;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean isTable() {
            return this.isTable;
        }
    }

    private ChatShareMarkdownChunker() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Chunk> split(String markdown) {
        String str;
        ChatShareMarkdownChunker chatShareMarkdownChunker = this;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        int i = 1;
        List lines = StringsKt.split$default((CharSequence) markdown, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        List chunks = new ArrayList();
        List prose = new ArrayList();
        String fence = null;
        int i2 = 0;
        while (i2 < lines.size()) {
            String line = (String) lines.get(i2);
            char[] cArr = new char[i];
            cArr[0] = ' ';
            String lead = StringsKt.trimStart(line, cArr);
            int indent = line.length() - lead.length();
            String marker = indent <= 3 ? chatShareMarkdownChunker.fenceMarker(lead) : null;
            if (marker != null) {
                if (fence == null) {
                    str = marker;
                } else {
                    if (StringsKt.startsWith$default(lead, fence, false, 2, (Object) null)) {
                        str = null;
                    }
                    prose.add(line);
                    i2++;
                    i = 1;
                }
                fence = str;
                prose.add(line);
                i2++;
                i = 1;
            } else if (fence == null && indent <= 3 && StringsKt.contains$default((CharSequence) line, (CharSequence) "|", false, 2, (Object) null) && i2 + 1 < lines.size() && chatShareMarkdownChunker.isSeparator((String) lines.get(i2 + 1))) {
                split$flushProse(prose, chunks);
                List table = CollectionsKt.mutableListOf(line, lines.get(i2 + 1));
                i2 += 2;
                while (i2 < lines.size() && StringsKt.contains$default((CharSequence) lines.get(i2), (CharSequence) "|", false, 2, (Object) null) && !StringsKt.isBlank((CharSequence) lines.get(i2))) {
                    table.add(lines.get(i2));
                    i2++;
                }
                chunks.add(new Chunk(CollectionsKt.joinToString$default(table, StringUtils.LF, null, null, 0, null, null, 62, null) + StringUtils.LF, true));
                chatShareMarkdownChunker = this;
                i = 1;
            } else {
                prose.add(line);
                i2++;
                chatShareMarkdownChunker = this;
                i = 1;
            }
        }
        split$flushProse(prose, chunks);
        return chunks;
    }

    private static final void split$flushProse(List<String> list, List<Chunk> list2) {
        String text = CollectionsKt.joinToString$default(list, StringUtils.LF, null, null, 0, null, null, 62, null);
        if (!StringsKt.isBlank(text)) {
            list2.add(new Chunk(text, false));
        }
        list.clear();
    }

    private final String fenceMarker(String lead) {
        if (StringsKt.startsWith$default(lead, "```", false, 2, (Object) null)) {
            return "```";
        }
        if (StringsKt.startsWith$default(lead, "~~~", false, 2, (Object) null)) {
            return "~~~";
        }
        return null;
    }

    public final boolean isSeparator(String line) {
        boolean z;
        Intrinsics.checkNotNullParameter(line, "line");
        int i = 2;
        String core = StringsKt.trim(line, ' ', '\t');
        if (!StringsKt.contains$default((CharSequence) core, (CharSequence) "-", false, 2, (Object) null)) {
            return false;
        }
        if (StringsKt.startsWith$default(core, "|", false, 2, (Object) null)) {
            core = StringsKt.drop(core, 1);
        }
        if (StringsKt.endsWith$default(core, "|", false, 2, (Object) null)) {
            core = StringsKt.dropLast(core, 1);
        }
        List<String> cells = StringsKt.split$default((CharSequence) core, new String[]{"|"}, false, 0, 6, (Object) null);
        if (cells.isEmpty()) {
            return false;
        }
        for (String cell : cells) {
            char[] cArr = new char[i];
            // fill-array-data instruction
            cArr[0] = ' ';
            cArr[1] = '\t';
            String c = StringsKt.trim(cell, cArr);
            if (StringsKt.startsWith$default(c, ":", false, i, (Object) null)) {
                c = StringsKt.drop(c, 1);
            }
            if (StringsKt.endsWith$default(c, ":", false, i, (Object) null)) {
                c = StringsKt.dropLast(c, 1);
            }
            if (!(c.length() == 0)) {
                CharSequence $this$all$iv = c;
                int i2 = 0;
                while (true) {
                    if (i2 < $this$all$iv.length()) {
                        char element$iv = $this$all$iv.charAt(i2);
                        if (!(element$iv == '-')) {
                            z = false;
                            break;
                        }
                        i2++;
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z) {
                    i = 2;
                }
            }
            return false;
        }
        return true;
    }
}
