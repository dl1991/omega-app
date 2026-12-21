package com.openminis.app.diagnostics;

import com.mibot.cap.phone.shell.ShellService;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContentDiag.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000bJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/diagnostics/ContentDiag;", "", "<init>", "()V", "FENCE", "Lkotlin/text/Regex;", "TABLE_SEP", "DISPLAY_MATH_DOLLAR", "DISPLAY_MATH_BRACKET", "INLINE_MATH_PAREN", "summarize", "Lcom/openminis/app/diagnostics/ContentDiag$Summary;", "text", "", "current", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/openminis/app/diagnostics/ContentDiag$RenderMarker;", "setCurrentRender", "", "sessionId", "messageId", ShellService.KEY_COPY_SUMMARY, "clearCurrentRender", "currentRenderLogFields", "Summary", "RenderMarker", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentDiag {
    public static final ContentDiag INSTANCE = new ContentDiag();
    private static final Regex FENCE = new Regex("(?m)^\\s{0,3}(```|~~~)");
    private static final Regex TABLE_SEP = new Regex("(?m)^\\s*\\|?\\s*:?-{2,}:?\\s*(\\|\\s*:?-{2,}:?\\s*)+\\|?\\s*$");
    private static final Regex DISPLAY_MATH_DOLLAR = new Regex("\\$\\$");
    private static final Regex DISPLAY_MATH_BRACKET = new Regex("\\\\\\[");
    private static final Regex INLINE_MATH_PAREN = new Regex("\\\\\\(");
    private static final AtomicReference<RenderMarker> current = new AtomicReference<>(null);
    public static final int $stable = 8;

    private ContentDiag() {
    }

    /* JADX INFO: compiled from: ContentDiag.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015¨\u0006'"}, d2 = {"Lcom/openminis/app/diagnostics/ContentDiag$Summary;", "", "chars", "", "lines", "paragraphs", "tableCount", "codeBlockCount", "mathCount", "<init>", "(IIIIII)V", "getChars", "()I", "getLines", "getParagraphs", "getTableCount", "getCodeBlockCount", "getMathCount", "hasTable", "", "getHasTable", "()Z", "hasCodeBlock", "getHasCodeBlock", "hasMath", "getHasMath", "asLogFields", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 0;
        private final int chars;
        private final int codeBlockCount;
        private final int lines;
        private final int mathCount;
        private final int paragraphs;
        private final int tableCount;

        public static /* synthetic */ Summary copy$default(Summary summary, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = summary.chars;
            }
            if ((i7 & 2) != 0) {
                i2 = summary.lines;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = summary.paragraphs;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = summary.tableCount;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = summary.codeBlockCount;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = summary.mathCount;
            }
            return summary.copy(i, i8, i9, i10, i11, i6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getChars() {
            return this.chars;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getLines() {
            return this.lines;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getParagraphs() {
            return this.paragraphs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTableCount() {
            return this.tableCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getCodeBlockCount() {
            return this.codeBlockCount;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMathCount() {
            return this.mathCount;
        }

        public final Summary copy(int chars, int lines, int paragraphs, int tableCount, int codeBlockCount, int mathCount) {
            return new Summary(chars, lines, paragraphs, tableCount, codeBlockCount, mathCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return this.chars == summary.chars && this.lines == summary.lines && this.paragraphs == summary.paragraphs && this.tableCount == summary.tableCount && this.codeBlockCount == summary.codeBlockCount && this.mathCount == summary.mathCount;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.chars) * 31) + Integer.hashCode(this.lines)) * 31) + Integer.hashCode(this.paragraphs)) * 31) + Integer.hashCode(this.tableCount)) * 31) + Integer.hashCode(this.codeBlockCount)) * 31) + Integer.hashCode(this.mathCount);
        }

        public String toString() {
            return "Summary(chars=" + this.chars + ", lines=" + this.lines + ", paragraphs=" + this.paragraphs + ", tableCount=" + this.tableCount + ", codeBlockCount=" + this.codeBlockCount + ", mathCount=" + this.mathCount + ")";
        }

        public Summary(int chars, int lines, int paragraphs, int tableCount, int codeBlockCount, int mathCount) {
            this.chars = chars;
            this.lines = lines;
            this.paragraphs = paragraphs;
            this.tableCount = tableCount;
            this.codeBlockCount = codeBlockCount;
            this.mathCount = mathCount;
        }

        public final int getChars() {
            return this.chars;
        }

        public final int getLines() {
            return this.lines;
        }

        public final int getParagraphs() {
            return this.paragraphs;
        }

        public final int getTableCount() {
            return this.tableCount;
        }

        public final int getCodeBlockCount() {
            return this.codeBlockCount;
        }

        public final int getMathCount() {
            return this.mathCount;
        }

        public final boolean getHasTable() {
            return this.tableCount > 0;
        }

        public final boolean getHasCodeBlock() {
            return this.codeBlockCount > 0;
        }

        public final boolean getHasMath() {
            return this.mathCount > 0;
        }

        public final String asLogFields() {
            return "chars=" + this.chars + " lines=" + this.lines + " paragraphs=" + this.paragraphs + " hasTable=" + getHasTable() + " tableCount=" + this.tableCount + " hasCodeBlock=" + getHasCodeBlock() + " codeBlockCount=" + this.codeBlockCount + " hasMath=" + getHasMath() + " mathCount=" + this.mathCount;
        }
    }

    public final Summary summarize(String text) {
        int count$iv;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return new Summary(0, 0, 0, 0, 0, 0);
        }
        String $this$count$iv = text;
        int count$iv2 = 0;
        for (int i = 0; i < $this$count$iv.length(); i++) {
            char element$iv = $this$count$iv.charAt(i);
            char it = element$iv == '\n' ? (char) 1 : (char) 0;
            if (it != 0) {
                count$iv2++;
            }
        }
        int lines = count$iv2 + 1;
        Iterable $this$count$iv2 = new Regex("\\n\\s*\\n").split(text, 0);
        if (($this$count$iv2 instanceof Collection) && ((Collection) $this$count$iv2).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv2 : $this$count$iv2) {
                String it2 = (String) element$iv2;
                if (!StringsKt.isBlank(it2) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int paragraphs = RangesKt.coerceAtLeast(count$iv, 1);
        int fenceMarkers = SequencesKt.count(Regex.findAll$default(FENCE, text, 0, 2, null));
        int codeBlockCount = (fenceMarkers + 1) / 2;
        int tableCount = SequencesKt.count(Regex.findAll$default(TABLE_SEP, text, 0, 2, null));
        int displayDollar = SequencesKt.count(Regex.findAll$default(DISPLAY_MATH_DOLLAR, text, 0, 2, null)) / 2;
        int displayBracket = SequencesKt.count(Regex.findAll$default(DISPLAY_MATH_BRACKET, text, 0, 2, null));
        int inlineParen = SequencesKt.count(Regex.findAll$default(INLINE_MATH_PAREN, text, 0, 2, null));
        int mathCount = displayDollar + displayBracket + inlineParen;
        return new Summary(text.length(), lines, paragraphs, tableCount, codeBlockCount, mathCount);
    }

    /* JADX INFO: compiled from: ContentDiag.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/diagnostics/ContentDiag$RenderMarker;", "", "sessionId", "", "messageId", ShellService.KEY_COPY_SUMMARY, "Lcom/openminis/app/diagnostics/ContentDiag$Summary;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/diagnostics/ContentDiag$Summary;)V", "getSessionId", "()Ljava/lang/String;", "getMessageId", "getSummary", "()Lcom/openminis/app/diagnostics/ContentDiag$Summary;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RenderMarker {
        public static final int $stable = 0;
        private final String messageId;
        private final String sessionId;
        private final Summary summary;

        public static /* synthetic */ RenderMarker copy$default(RenderMarker renderMarker, String str, String str2, Summary summary, int i, Object obj) {
            if ((i & 1) != 0) {
                str = renderMarker.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = renderMarker.messageId;
            }
            if ((i & 4) != 0) {
                summary = renderMarker.summary;
            }
            return renderMarker.copy(str, str2, summary);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Summary getSummary() {
            return this.summary;
        }

        public final RenderMarker copy(String sessionId, String messageId, Summary summary) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(summary, "summary");
            return new RenderMarker(sessionId, messageId, summary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderMarker)) {
                return false;
            }
            RenderMarker renderMarker = (RenderMarker) other;
            return Intrinsics.areEqual(this.sessionId, renderMarker.sessionId) && Intrinsics.areEqual(this.messageId, renderMarker.messageId) && Intrinsics.areEqual(this.summary, renderMarker.summary);
        }

        public int hashCode() {
            return (((this.sessionId.hashCode() * 31) + this.messageId.hashCode()) * 31) + this.summary.hashCode();
        }

        public String toString() {
            return "RenderMarker(sessionId=" + this.sessionId + ", messageId=" + this.messageId + ", summary=" + this.summary + ")";
        }

        public RenderMarker(String sessionId, String messageId, Summary summary) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(summary, "summary");
            this.sessionId = sessionId;
            this.messageId = messageId;
            this.summary = summary;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final Summary getSummary() {
            return this.summary;
        }
    }

    public final void setCurrentRender(String sessionId, String messageId, Summary summary) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(summary, "summary");
        current.set(new RenderMarker(sessionId, messageId, summary));
    }

    public final void clearCurrentRender(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        RenderMarker cur = current.get();
        if (cur == null || !Intrinsics.areEqual(cur.getMessageId(), messageId)) {
            return;
        }
        current.set(null);
    }

    public final String currentRenderLogFields() {
        RenderMarker cur = current.get();
        if (cur == null) {
            return "";
        }
        return " renderSession=" + cur.getSessionId() + " renderMsg=" + cur.getMessageId() + StringUtils.SPACE + cur.getSummary().asLogFields();
    }
}
