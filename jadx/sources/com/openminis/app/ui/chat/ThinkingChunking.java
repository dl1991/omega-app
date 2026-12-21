package com.openminis.app.ui.chat;

import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: ThinkingChunking.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005J(\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J$\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001c\u001a\u00020\u0005J\u0014\u0010\u001d\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ \u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\"J\u0016\u0010#\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005J\u001c\u0010$\u001a\u00020%2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u001f\u001a\u00020\u0005J\u0016\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u000bJ\u000e\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/openminis/app/ui/chat/ThinkingChunking;", "", "<init>", "()V", "CHUNK_LINES", "", "CHUNK_MAX_CHARS", "INITIAL_CHUNKS", "INITIAL_CHAR_CAP", "BATCH_CHUNKS", "SLOW_BATCH_MS", "", "chunks", "", "Lcom/openminis/app/ui/chat/ThinkingChunking$Chunk;", "text", "", "lines", "maxChars", "graphemeCut", "graphemes", "Ljava/text/BreakIterator;", "pos", "limit", "joined", "", MainScreenWatch.KEY_AT, "chunkText", "index", "initialCount", "nextCount", "revealed", "total", "pacing", "Lcom/openminis/app/ui/chat/ThinkingChunking$Pacing;", "hasMore", "renderedRange", "Lkotlin/ranges/IntRange;", "paceAfter", "frameMs", "copyText", "full", "Chunk", "Pacing", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThinkingChunking {
    public static final int $stable = 0;
    public static final int BATCH_CHUNKS = 5;
    public static final int CHUNK_LINES = 40;
    public static final int CHUNK_MAX_CHARS = 4000;
    public static final int INITIAL_CHAR_CAP = 10240;
    public static final int INITIAL_CHUNKS = 5;
    public static final ThinkingChunking INSTANCE = new ThinkingChunking();
    public static final long SLOW_BATCH_MS = 500;

    private ThinkingChunking() {
    }

    /* JADX INFO: compiled from: ThinkingChunking.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/chat/ThinkingChunking$Chunk;", "", RootControl.KEY_START, "", "end", "<init>", "(II)V", "getStart", "()I", "getEnd", "length", "getLength", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Chunk {
        public static final int $stable = 0;
        private final int end;
        private final int start;

        public static /* synthetic */ Chunk copy$default(Chunk chunk, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = chunk.start;
            }
            if ((i3 & 2) != 0) {
                i2 = chunk.end;
            }
            return chunk.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        public final Chunk copy(int start, int end) {
            return new Chunk(start, end);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chunk)) {
                return false;
            }
            Chunk chunk = (Chunk) other;
            return this.start == chunk.start && this.end == chunk.end;
        }

        public int hashCode() {
            return (Integer.hashCode(this.start) * 31) + Integer.hashCode(this.end);
        }

        public String toString() {
            return "Chunk(start=" + this.start + ", end=" + this.end + ")";
        }

        public Chunk(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int getLength() {
            return this.end - this.start;
        }
    }

    /* JADX INFO: compiled from: ThinkingChunking.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/ThinkingChunking$Pacing;", "", "batch", "", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "", "<init>", "(IZ)V", "getBatch", "()I", "getAuto", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pacing {
        public static final int $stable = 0;
        private final boolean auto;
        private final int batch;

        /* JADX WARN: Multi-variable type inference failed */
        public Pacing() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }

        public static /* synthetic */ Pacing copy$default(Pacing pacing, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pacing.batch;
            }
            if ((i2 & 2) != 0) {
                z = pacing.auto;
            }
            return pacing.copy(i, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBatch() {
            return this.batch;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAuto() {
            return this.auto;
        }

        public final Pacing copy(int batch, boolean auto) {
            return new Pacing(batch, auto);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pacing)) {
                return false;
            }
            Pacing pacing = (Pacing) other;
            return this.batch == pacing.batch && this.auto == pacing.auto;
        }

        public int hashCode() {
            return (Integer.hashCode(this.batch) * 31) + Boolean.hashCode(this.auto);
        }

        public String toString() {
            return "Pacing(batch=" + this.batch + ", auto=" + this.auto + ")";
        }

        public Pacing(int batch, boolean auto) {
            this.batch = batch;
            this.auto = auto;
        }

        public /* synthetic */ Pacing(int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 5 : i, (i2 & 2) != 0 ? true : z);
        }

        public final boolean getAuto() {
            return this.auto;
        }

        public final int getBatch() {
            return this.batch;
        }
    }

    public static /* synthetic */ List chunks$default(ThinkingChunking thinkingChunking, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 40;
        }
        if ((i3 & 4) != 0) {
            i2 = 4000;
        }
        return thinkingChunking.chunks(str, i, i2);
    }

    public final List<Chunk> chunks(String text, int lines, int maxChars) {
        int iGraphemeCut;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!(lines > 0 && maxChars > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (text.length() == 0) {
            return CollectionsKt.emptyList();
        }
        BreakIterator graphemes = BreakIterator.getCharacterInstance();
        graphemes.setText(text);
        ArrayList out = new ArrayList();
        int pos = 0;
        while (pos < text.length()) {
            int limit = Math.min(text.length(), pos + maxChars);
            int end = -1;
            int seen = 0;
            for (int i = pos; i < limit; i++) {
                if (text.charAt(i) == '\n' && (seen = seen + 1) == lines) {
                    end = i + 1;
                    break;
                }
            }
            if (end < 0) {
                if (limit == text.length()) {
                    iGraphemeCut = limit;
                } else {
                    int nl = StringsKt.lastIndexOf$default((CharSequence) text, '\n', limit - 1, false, 4, (Object) null);
                    if (nl >= pos) {
                        iGraphemeCut = nl + 1;
                    } else {
                        Intrinsics.checkNotNull(graphemes);
                        iGraphemeCut = graphemeCut(text, graphemes, pos, limit);
                    }
                }
                end = iGraphemeCut;
            }
            out.add(new Chunk(pos, end));
            pos = end;
        }
        return out;
    }

    private final int graphemeCut(String text, BreakIterator graphemes, int pos, int limit) {
        int b = graphemes.isBoundary(limit) ? limit : graphemes.preceding(limit);
        while (b > pos && joined(text, b)) {
            b = graphemes.preceding(b);
        }
        if (b > pos) {
            return b;
        }
        int b2 = graphemes.following(pos);
        while (b2 < text.length() && joined(text, b2)) {
            b2 = graphemes.following(b2);
        }
        return b2;
    }

    private final boolean joined(String text, int at) {
        if (at <= 0 || at >= text.length()) {
            return false;
        }
        int next = text.codePointAt(at);
        if (text.charAt(at - 1) != 8205 && next != 8205) {
            if (!(65024 <= next && next < 65040)) {
                if (!(127995 <= next && next < 128000)) {
                    if (!(917536 <= next && next < 917632)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final String chunkText(String text, List<Chunk> chunks, int index) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        Chunk it = chunks.get(index);
        String strSubstring = text.substring(it.getStart(), it.getEnd());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final int initialCount(List<Chunk> chunks) {
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        if (chunks.isEmpty()) {
            return 0;
        }
        int count = 0;
        int chars = 0;
        for (Chunk c : CollectionsKt.take(chunks, 5)) {
            chars += c.getLength();
            count++;
            if (chars >= 10240) {
                break;
            }
        }
        return count;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ int nextCount$default(ThinkingChunking thinkingChunking, int i, int i2, Pacing pacing, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            pacing = new Pacing(0, 0 == true ? 1 : 0, 3, null);
        }
        return thinkingChunking.nextCount(i, i2, pacing);
    }

    public final int nextCount(int revealed, int total, Pacing pacing) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        return Math.min(total, pacing.getBatch() + revealed);
    }

    public final boolean hasMore(int revealed, int total) {
        return revealed < total;
    }

    public final IntRange renderedRange(List<Chunk> chunks, int revealed) {
        Intrinsics.checkNotNullParameter(chunks, "chunks");
        return (revealed <= 0 || chunks.isEmpty()) ? IntRange.INSTANCE.getEMPTY() : RangesKt.until(0, chunks.get(Math.min(revealed, chunks.size()) - 1).getEnd());
    }

    public final Pacing paceAfter(Pacing pacing, long frameMs) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        return frameMs >= 500 ? new Pacing(1, false) : pacing;
    }

    public final String copyText(String full) {
        Intrinsics.checkNotNullParameter(full, "full");
        return full;
    }
}
