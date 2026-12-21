package com.openminis.app.ui.markdown;

import android.util.Log;
import com.mibot.cap.phone.a11y.AndroidScreen;
import com.mibot.cap.phone.a11y.WheelDriver;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MarkdownParser.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0018\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005STUVWB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\bJ\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010\u001d\u001a\u00020\bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\bH\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\bH\u0002J,\u0010&\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)\u0018\u00010'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\u0006\u0010+\u001a\u00020)H\u0002J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u001f2\u0006\u0010%\u001a\u00020\bH\u0002J\"\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u001f0'2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020)H\u0002J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0002J'\u00103\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020\bH\u0002¢\u0006\u0002\u00107J\u0010\u00108\u001a\u0002092\u0006\u00104\u001a\u00020\bH\u0002J\u0010\u0010:\u001a\u00020$2\u0006\u0010;\u001a\u00020\bH\u0002J)\u0010<\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020)2\b\u0010=\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0002\u0010>J)\u0010?\u001a\u0004\u0018\u00010)2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020)2\b\u0010=\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0002\u0010>J\u0010\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0010\u0010B\u001a\u00020$2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0010\u0010C\u001a\u00020$2\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0018\u0010D\u001a\u00020)2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020)H\u0002J\u0018\u0010E\u001a\u00020$2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020)H\u0002J\u0018\u0010F\u001a\u00020$2\u0006\u00104\u001a\u00020\b2\u0006\u0010G\u001a\u00020)H\u0002J\u0018\u0010H\u001a\u00020$2\u0006\u00104\u001a\u00020\b2\u0006\u0010G\u001a\u00020)H\u0002J\u0010\u0010I\u001a\u00020$2\u0006\u0010\"\u001a\u00020\bH\u0002J\u0010\u0010J\u001a\u00020$2\u0006\u0010\"\u001a\u00020\bH\u0002J*\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020.0\u001fH\u0002J*\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010O\u001a\u00020\u00182\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0QH\u0002J*\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f2\u0006\u0010\"\u001a\u00020\b2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020.0QH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser;", "", "<init>", "()V", "ORC", "", "nativeVideoExts", "", "", "nativeAudioExts", "standaloneImageRegex", "Lkotlin/text/Regex;", "thematicBreakRegex", "headingRegex", "bulletItemRegex", "bulletMarkerRegex", "bulletStartRegex", "numberedItemRegex", "numberedStartRegex", "tableSeparatorCellRegex", "blankLineRegex", "trailingNewlineRegex", "mathPlaceholderRegex", "mediaBlockFor", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "alt", "url", "parseWithMath", "Lcom/openminis/app/ui/markdown/MarkdownParser$ParseResult;", "markdown", "parse", "", "parseListItem", "Lcom/openminis/app/ui/markdown/MarkdownParser$ListItem;", "content", "isTableSeparator", "", "line", "parseTable", "Lkotlin/Pair;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Table;", "", "lines", "startIdx", "splitTableRow", "extractMath", "Lcom/openminis/app/ui/markdown/MarkdownParser$MathSpan;", "makePlaceholder", "idx", "stripBlockquoteMarkers", "latex", "findClose", "chars", "from", "close", "(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/Integer;", "buildCodeMask", "", "isPlausibleDisplayBody", "body", "findDoubleDollar", "codeMask", "(Ljava/lang/String;I[Z)Ljava/lang/Integer;", "findSingleDollar", "isAsciiDigit", "c", "isAsciiUpper", "isAsciiLower", "variableNameLength", "isBracedVariable", "startsAmountOrVariable", "at", "opensVariable", "looksLikeMath", "isTablePipeArtifact", "restoreMath", "blocks", "spans", "restoreBlock", "block", "map", "", "restoreParagraph", "Block", "MathSpan", "ParseResult", "ListItem", "Alignment", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class MarkdownParser {
    private static final char ORC = 65532;
    public static final MarkdownParser INSTANCE = new MarkdownParser();
    private static final Set<String> nativeVideoExts = SetsKt.setOf(new String[]{"mp4", "mov", "m4v", "avi", "mkv", "webm"});
    private static final Set<String> nativeAudioExts = SetsKt.setOf(new String[]{"mp3", "m4a", "wav", "aac", "ogg", "flac"});
    private static final Regex standaloneImageRegex = new Regex("^\\s*!\\[([^\\]]*)\\]\\(([^)\\s]+)\\)\\s*$");
    private static final Regex thematicBreakRegex = new Regex("^\\s{0,3}([-*_])\\s*\\1\\s*\\1(\\s*\\1)*\\s*$");
    private static final Regex headingRegex = new Regex("^(#{1,6})\\s+(.+)$");
    private static final Regex bulletItemRegex = new Regex("^\\s{0,3}[-*+]\\s+(.*)$");
    private static final Regex bulletMarkerRegex = new Regex("^\\s{0,3}[-*+]\\s");
    private static final Regex bulletStartRegex = new Regex("^\\s{0,3}[-*+]\\s+");
    private static final Regex numberedItemRegex = new Regex("^\\s{0,3}(\\d{1,2})[.)\\s]\\s*(.*)$");
    private static final Regex numberedStartRegex = new Regex("^\\s{0,3}\\d{1,2}[.)\\s]\\s");
    private static final Regex tableSeparatorCellRegex = new Regex("^:?-+:?$");
    private static final Regex blankLineRegex = new Regex("\\n[ \\t]*\\n");
    private static final Regex trailingNewlineRegex = new Regex("\\n[ \\t]*$");
    private static final Regex mathPlaceholderRegex = new Regex("￼MATH(\\d+)￼");
    public static final int $stable = 8;

    private MarkdownParser() {
    }

    /* JADX INFO: compiled from: MarkdownParser.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "", "<init>", "()V", "Heading", "Paragraph", "CodeBlock", "Blockquote", "BulletList", "NumberedList", "Table", "ThematicBreak", "MathBlock", "Image", "Video", "Audio", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Audio;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Blockquote;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$BulletList;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$CodeBlock;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Heading;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Image;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$MathBlock;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$NumberedList;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Paragraph;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Table;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$ThematicBreak;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Video;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public static abstract class Block {
        public static final int $stable = 0;

        public /* synthetic */ Block(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Heading;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "level", "", "content", "", "<init>", "(ILjava/lang/String;)V", "getLevel", "()I", "getContent", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Heading extends Block {
            public static final int $stable = 0;
            private final String content;
            private final int level;

            public static /* synthetic */ Heading copy$default(Heading heading, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = heading.level;
                }
                if ((i2 & 2) != 0) {
                    str = heading.content;
                }
                return heading.copy(i, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getLevel() {
                return this.level;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            public final Heading copy(int level, String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                return new Heading(level, content);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Heading)) {
                    return false;
                }
                Heading heading = (Heading) other;
                return this.level == heading.level && Intrinsics.areEqual(this.content, heading.content);
            }

            public int hashCode() {
                return (Integer.hashCode(this.level) * 31) + this.content.hashCode();
            }

            public String toString() {
                return "Heading(level=" + this.level + ", content=" + this.content + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Heading(int level, String content) {
                super(null);
                Intrinsics.checkNotNullParameter(content, "content");
                this.level = level;
                this.content = content;
            }

            public final String getContent() {
                return this.content;
            }

            public final int getLevel() {
                return this.level;
            }
        }

        private Block() {
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Paragraph;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "content", "", "<init>", "(Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Paragraph extends Block {
            public static final int $stable = 0;
            private final String content;

            public static /* synthetic */ Paragraph copy$default(Paragraph paragraph, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = paragraph.content;
                }
                return paragraph.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            public final Paragraph copy(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                return new Paragraph(content);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Paragraph) && Intrinsics.areEqual(this.content, ((Paragraph) other).content);
            }

            public int hashCode() {
                return this.content.hashCode();
            }

            public String toString() {
                return "Paragraph(content=" + this.content + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Paragraph(String content) {
                super(null);
                Intrinsics.checkNotNullParameter(content, "content");
                this.content = content;
            }

            public final String getContent() {
                return this.content;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$CodeBlock;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "language", "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLanguage", "()Ljava/lang/String;", "getCode", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class CodeBlock extends Block {
            public static final int $stable = 0;
            private final String code;
            private final String language;

            public static /* synthetic */ CodeBlock copy$default(CodeBlock codeBlock, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = codeBlock.language;
                }
                if ((i & 2) != 0) {
                    str2 = codeBlock.code;
                }
                return codeBlock.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLanguage() {
                return this.language;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            public final CodeBlock copy(String language, String code) {
                Intrinsics.checkNotNullParameter(language, "language");
                Intrinsics.checkNotNullParameter(code, "code");
                return new CodeBlock(language, code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CodeBlock)) {
                    return false;
                }
                CodeBlock codeBlock = (CodeBlock) other;
                return Intrinsics.areEqual(this.language, codeBlock.language) && Intrinsics.areEqual(this.code, codeBlock.code);
            }

            public int hashCode() {
                return (this.language.hashCode() * 31) + this.code.hashCode();
            }

            public String toString() {
                return "CodeBlock(language=" + this.language + ", code=" + this.code + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CodeBlock(String language, String code) {
                super(null);
                Intrinsics.checkNotNullParameter(language, "language");
                Intrinsics.checkNotNullParameter(code, "code");
                this.language = language;
                this.code = code;
            }

            public final String getCode() {
                return this.code;
            }

            public final String getLanguage() {
                return this.language;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Blockquote;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "blocks", "", "<init>", "(Ljava/util/List;)V", "getBlocks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Blockquote extends Block {
            public static final int $stable = 8;
            private final List<Block> blocks;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Blockquote copy$default(Blockquote blockquote, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = blockquote.blocks;
                }
                return blockquote.copy(list);
            }

            public final List<Block> component1() {
                return this.blocks;
            }

            public final Blockquote copy(List<? extends Block> blocks) {
                Intrinsics.checkNotNullParameter(blocks, "blocks");
                return new Blockquote(blocks);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Blockquote) && Intrinsics.areEqual(this.blocks, ((Blockquote) other).blocks);
            }

            public int hashCode() {
                return this.blocks.hashCode();
            }

            public String toString() {
                return "Blockquote(blocks=" + this.blocks + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Blockquote(List<? extends Block> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "blocks");
                this.blocks = list;
            }

            public final List<Block> getBlocks() {
                return this.blocks;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$BulletList;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "items", "", "Lcom/openminis/app/ui/markdown/MarkdownParser$ListItem;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class BulletList extends Block {
            public static final int $stable = 8;
            private final List<ListItem> items;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BulletList copy$default(BulletList bulletList, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = bulletList.items;
                }
                return bulletList.copy(list);
            }

            public final List<ListItem> component1() {
                return this.items;
            }

            public final BulletList copy(List<ListItem> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new BulletList(items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BulletList) && Intrinsics.areEqual(this.items, ((BulletList) other).items);
            }

            public int hashCode() {
                return this.items.hashCode();
            }

            public String toString() {
                return "BulletList(items=" + this.items + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BulletList(List<ListItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.items = list;
            }

            public final List<ListItem> getItems() {
                return this.items;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$NumberedList;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "startNumber", "", "items", "", "Lcom/openminis/app/ui/markdown/MarkdownParser$ListItem;", "<init>", "(ILjava/util/List;)V", "getStartNumber", "()I", "getItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class NumberedList extends Block {
            public static final int $stable = 8;
            private final List<ListItem> items;
            private final int startNumber;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ NumberedList copy$default(NumberedList numberedList, int i, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = numberedList.startNumber;
                }
                if ((i2 & 2) != 0) {
                    list = numberedList.items;
                }
                return numberedList.copy(i, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getStartNumber() {
                return this.startNumber;
            }

            public final List<ListItem> component2() {
                return this.items;
            }

            public final NumberedList copy(int startNumber, List<ListItem> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                return new NumberedList(startNumber, items);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NumberedList)) {
                    return false;
                }
                NumberedList numberedList = (NumberedList) other;
                return this.startNumber == numberedList.startNumber && Intrinsics.areEqual(this.items, numberedList.items);
            }

            public int hashCode() {
                return (Integer.hashCode(this.startNumber) * 31) + this.items.hashCode();
            }

            public String toString() {
                return "NumberedList(startNumber=" + this.startNumber + ", items=" + this.items + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NumberedList(int startNumber, List<ListItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "items");
                this.startNumber = startNumber;
                this.items = list;
            }

            public final List<ListItem> getItems() {
                return this.items;
            }

            public final int getStartNumber() {
                return this.startNumber;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J?\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Table;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "headers", "", "", "alignments", "Lcom/openminis/app/ui/markdown/MarkdownParser$Alignment;", "rows", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "getAlignments", "getRows", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Table extends Block {
            public static final int $stable = 8;
            private final List<Alignment> alignments;
            private final List<String> headers;
            private final List<List<String>> rows;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Table copy$default(Table table, List list, List list2, List list3, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = table.headers;
                }
                if ((i & 2) != 0) {
                    list2 = table.alignments;
                }
                if ((i & 4) != 0) {
                    list3 = table.rows;
                }
                return table.copy(list, list2, list3);
            }

            public final List<String> component1() {
                return this.headers;
            }

            public final List<Alignment> component2() {
                return this.alignments;
            }

            public final List<List<String>> component3() {
                return this.rows;
            }

            public final Table copy(List<String> headers, List<? extends Alignment> alignments, List<? extends List<String>> rows) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter(alignments, "alignments");
                Intrinsics.checkNotNullParameter(rows, "rows");
                return new Table(headers, alignments, rows);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Table)) {
                    return false;
                }
                Table table = (Table) other;
                return Intrinsics.areEqual(this.headers, table.headers) && Intrinsics.areEqual(this.alignments, table.alignments) && Intrinsics.areEqual(this.rows, table.rows);
            }

            public int hashCode() {
                return (((this.headers.hashCode() * 31) + this.alignments.hashCode()) * 31) + this.rows.hashCode();
            }

            public String toString() {
                return "Table(headers=" + this.headers + ", alignments=" + this.alignments + ", rows=" + this.rows + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public Table(List<String> list, List<? extends Alignment> list2, List<? extends List<String>> list3) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "headers");
                Intrinsics.checkNotNullParameter(list2, "alignments");
                Intrinsics.checkNotNullParameter(list3, "rows");
                this.headers = list;
                this.alignments = list2;
                this.rows = list3;
            }

            public final List<Alignment> getAlignments() {
                return this.alignments;
            }

            public final List<String> getHeaders() {
                return this.headers;
            }

            public final List<List<String>> getRows() {
                return this.rows;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$ThematicBreak;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class ThematicBreak extends Block {
            public static final int $stable = 0;
            public static final ThematicBreak INSTANCE = new ThematicBreak();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ThematicBreak)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1720480688;
            }

            public String toString() {
                return "ThematicBreak";
            }

            private ThematicBreak() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$MathBlock;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "latex", "", "<init>", "(Ljava/lang/String;)V", "getLatex", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class MathBlock extends Block {
            public static final int $stable = 0;
            private final String latex;

            public static /* synthetic */ MathBlock copy$default(MathBlock mathBlock, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mathBlock.latex;
                }
                return mathBlock.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLatex() {
                return this.latex;
            }

            public final MathBlock copy(String latex) {
                Intrinsics.checkNotNullParameter(latex, "latex");
                return new MathBlock(latex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MathBlock) && Intrinsics.areEqual(this.latex, ((MathBlock) other).latex);
            }

            public int hashCode() {
                return this.latex.hashCode();
            }

            public String toString() {
                return "MathBlock(latex=" + this.latex + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MathBlock(String latex) {
                super(null);
                Intrinsics.checkNotNullParameter(latex, "latex");
                this.latex = latex;
            }

            public final String getLatex() {
                return this.latex;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Image;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "alt", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Image extends Block {
            public static final int $stable = 0;
            private final String alt;
            private final String url;

            public static /* synthetic */ Image copy$default(Image image, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = image.alt;
                }
                if ((i & 2) != 0) {
                    str2 = image.url;
                }
                return image.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAlt() {
                return this.alt;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final Image copy(String alt, String url) {
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Image(alt, url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Image)) {
                    return false;
                }
                Image image = (Image) other;
                return Intrinsics.areEqual(this.alt, image.alt) && Intrinsics.areEqual(this.url, image.url);
            }

            public int hashCode() {
                return (this.alt.hashCode() * 31) + this.url.hashCode();
            }

            public String toString() {
                return "Image(alt=" + this.alt + ", url=" + this.url + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Image(String alt, String url) {
                super(null);
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                this.alt = alt;
                this.url = url;
            }

            public final String getAlt() {
                return this.alt;
            }

            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Video;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "alt", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Video extends Block {
            public static final int $stable = 0;
            private final String alt;
            private final String url;

            public static /* synthetic */ Video copy$default(Video video, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = video.alt;
                }
                if ((i & 2) != 0) {
                    str2 = video.url;
                }
                return video.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAlt() {
                return this.alt;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final Video copy(String alt, String url) {
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Video(alt, url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Video)) {
                    return false;
                }
                Video video = (Video) other;
                return Intrinsics.areEqual(this.alt, video.alt) && Intrinsics.areEqual(this.url, video.url);
            }

            public int hashCode() {
                return (this.alt.hashCode() * 31) + this.url.hashCode();
            }

            public String toString() {
                return "Video(alt=" + this.alt + ", url=" + this.url + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Video(String alt, String url) {
                super(null);
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                this.alt = alt;
                this.url = url;
            }

            public final String getAlt() {
                return this.alt;
            }

            public final String getUrl() {
                return this.url;
            }
        }

        /* JADX INFO: compiled from: MarkdownParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Block$Audio;", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "alt", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
        public static final /* data */ class Audio extends Block {
            public static final int $stable = 0;
            private final String alt;
            private final String url;

            public static /* synthetic */ Audio copy$default(Audio audio, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = audio.alt;
                }
                if ((i & 2) != 0) {
                    str2 = audio.url;
                }
                return audio.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAlt() {
                return this.alt;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final Audio copy(String alt, String url) {
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Audio(alt, url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Audio)) {
                    return false;
                }
                Audio audio = (Audio) other;
                return Intrinsics.areEqual(this.alt, audio.alt) && Intrinsics.areEqual(this.url, audio.url);
            }

            public int hashCode() {
                return (this.alt.hashCode() * 31) + this.url.hashCode();
            }

            public String toString() {
                return "Audio(alt=" + this.alt + ", url=" + this.url + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Audio(String alt, String url) {
                super(null);
                Intrinsics.checkNotNullParameter(alt, "alt");
                Intrinsics.checkNotNullParameter(url, "url");
                this.alt = alt;
                this.url = url;
            }

            public final String getAlt() {
                return this.alt;
            }

            public final String getUrl() {
                return this.url;
            }
        }
    }

    /* JADX INFO: compiled from: MarkdownParser.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$MathSpan;", "", "placeholder", "", "latex", "isBlock", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPlaceholder", "()Ljava/lang/String;", "getLatex", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public static final /* data */ class MathSpan {
        public static final int $stable = 0;
        private final boolean isBlock;
        private final String latex;
        private final String placeholder;

        public static /* synthetic */ MathSpan copy$default(MathSpan mathSpan, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mathSpan.placeholder;
            }
            if ((i & 2) != 0) {
                str2 = mathSpan.latex;
            }
            if ((i & 4) != 0) {
                z = mathSpan.isBlock;
            }
            return mathSpan.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLatex() {
            return this.latex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsBlock() {
            return this.isBlock;
        }

        public final MathSpan copy(String placeholder, String latex, boolean isBlock) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(latex, "latex");
            return new MathSpan(placeholder, latex, isBlock);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MathSpan)) {
                return false;
            }
            MathSpan mathSpan = (MathSpan) other;
            return Intrinsics.areEqual(this.placeholder, mathSpan.placeholder) && Intrinsics.areEqual(this.latex, mathSpan.latex) && this.isBlock == mathSpan.isBlock;
        }

        public int hashCode() {
            return (((this.placeholder.hashCode() * 31) + this.latex.hashCode()) * 31) + Boolean.hashCode(this.isBlock);
        }

        public String toString() {
            return "MathSpan(placeholder=" + this.placeholder + ", latex=" + this.latex + ", isBlock=" + this.isBlock + ")";
        }

        public MathSpan(String placeholder, String latex, boolean isBlock) {
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(latex, "latex");
            this.placeholder = placeholder;
            this.latex = latex;
            this.isBlock = isBlock;
        }

        public final String getLatex() {
            return this.latex;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        public final boolean isBlock() {
            return this.isBlock;
        }
    }

    /* JADX INFO: compiled from: MarkdownParser.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$ParseResult;", "", "blocks", "", "Lcom/openminis/app/ui/markdown/MarkdownParser$Block;", "mathSpans", "Lcom/openminis/app/ui/markdown/MarkdownParser$MathSpan;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getBlocks", "()Ljava/util/List;", "getMathSpans", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public static final /* data */ class ParseResult {
        public static final int $stable = 8;
        private final List<Block> blocks;
        private final List<MathSpan> mathSpans;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParseResult copy$default(ParseResult parseResult, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = parseResult.blocks;
            }
            if ((i & 2) != 0) {
                list2 = parseResult.mathSpans;
            }
            return parseResult.copy(list, list2);
        }

        public final List<Block> component1() {
            return this.blocks;
        }

        public final List<MathSpan> component2() {
            return this.mathSpans;
        }

        public final ParseResult copy(List<? extends Block> blocks, List<MathSpan> mathSpans) {
            Intrinsics.checkNotNullParameter(blocks, "blocks");
            Intrinsics.checkNotNullParameter(mathSpans, "mathSpans");
            return new ParseResult(blocks, mathSpans);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParseResult)) {
                return false;
            }
            ParseResult parseResult = (ParseResult) other;
            return Intrinsics.areEqual(this.blocks, parseResult.blocks) && Intrinsics.areEqual(this.mathSpans, parseResult.mathSpans);
        }

        public int hashCode() {
            return (this.blocks.hashCode() * 31) + this.mathSpans.hashCode();
        }

        public String toString() {
            return "ParseResult(blocks=" + this.blocks + ", mathSpans=" + this.mathSpans + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ParseResult(List<? extends Block> list, List<MathSpan> list2) {
            Intrinsics.checkNotNullParameter(list, "blocks");
            Intrinsics.checkNotNullParameter(list2, "mathSpans");
            this.blocks = list;
            this.mathSpans = list2;
        }

        public final List<Block> getBlocks() {
            return this.blocks;
        }

        public final List<MathSpan> getMathSpans() {
            return this.mathSpans;
        }
    }

    private final Block mediaBlockFor(String alt, String url) {
        Object obj;
        String lastSeg = StringsKt.substringAfterLast$default(url, '/', (String) null, 2, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            MarkdownParser markdownParser = this;
            obj = Result.constructor-impl(URLDecoder.decode(lastSeg, "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = lastSeg;
        }
        String decoded = (String) obj;
        Intrinsics.checkNotNull(decoded);
        String ext = StringsKt.substringAfterLast(decoded, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (nativeVideoExts.contains(ext)) {
            return new Block.Video(alt, url);
        }
        return nativeAudioExts.contains(ext) ? new Block.Audio(alt, url) : new Block.Image(alt, url);
    }

    /* JADX INFO: compiled from: MarkdownParser.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$ListItem;", "", "content", "", "checked", "", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getContent", "()Ljava/lang/String;", "getChecked", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/openminis/app/ui/markdown/MarkdownParser$ListItem;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public static final /* data */ class ListItem {
        public static final int $stable = 0;
        private final Boolean checked;
        private final String content;

        public static /* synthetic */ ListItem copy$default(ListItem listItem, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = listItem.content;
            }
            if ((i & 2) != 0) {
                bool = listItem.checked;
            }
            return listItem.copy(str, bool);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getChecked() {
            return this.checked;
        }

        public final ListItem copy(String content, Boolean checked) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new ListItem(content, checked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.areEqual(this.content, listItem.content) && Intrinsics.areEqual(this.checked, listItem.checked);
        }

        public int hashCode() {
            return (this.content.hashCode() * 31) + (this.checked == null ? 0 : this.checked.hashCode());
        }

        public String toString() {
            return "ListItem(content=" + this.content + ", checked=" + this.checked + ")";
        }

        public ListItem(String content, Boolean checked) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            this.checked = checked;
        }

        public /* synthetic */ ListItem(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : bool);
        }

        public final Boolean getChecked() {
            return this.checked;
        }

        public final String getContent() {
            return this.content;
        }
    }

    /* JADX INFO: compiled from: MarkdownParser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/markdown/MarkdownParser$Alignment;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public enum Alignment {
        LEFT,
        CENTER,
        RIGHT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Alignment> getEntries() {
            return $ENTRIES;
        }
    }

    public final ParseResult parseWithMath(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Pair<String, List<MathSpan>> pairExtractMath = extractMath(markdown);
        String cleaned = (String) pairExtractMath.component1();
        List<MathSpan> list = (List) pairExtractMath.component2();
        return new ParseResult(restoreMath(parse(cleaned), list), list);
    }

    public final List<Block> parse(String markdown) {
        MatchResult bm;
        MatchResult headingMatch;
        char c;
        String str;
        Pair<Block.Table, Integer> table;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        String str2 = "MdParser";
        Log.d("MdParser", "parse() len=" + markdown.length() + " preview=" + StringsKt.replace$default(StringsKt.take(markdown, 160), "\n", "\\n", false, 4, (Object) null));
        List<String> listLines = StringsKt.lines(markdown);
        List blocks = new ArrayList();
        int i = 0;
        while (i < listLines.size()) {
            String line = listLines.get(i);
            int i2 = 2;
            Object obj = null;
            if (StringsKt.startsWith$default(StringsKt.trimStart(line).toString(), "```", false, 2, (Object) null)) {
                int indent = StringsKt.indexOf$default(line, '`', 0, false, 6, (Object) null);
                String fence = StringsKt.trimStart(line).toString();
                String lang = StringsKt.trim(StringsKt.removePrefix(fence, "```")).toString();
                List codeLines = new ArrayList();
                i++;
                while (i < listLines.size()) {
                    String cl = listLines.get(i);
                    int indent2 = indent;
                    if (StringsKt.startsWith$default(StringsKt.trimStart(cl).toString(), "```", false, 2, (Object) null) && Intrinsics.areEqual(StringsKt.trim(cl).toString(), "```")) {
                        i++;
                        break;
                    }
                    codeLines.add(cl);
                    i++;
                    indent = indent2;
                }
                blocks.add(new Block.CodeBlock(lang, CollectionsKt.joinToString$default(codeLines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
            } else if (thematicBreakRegex.matches(line)) {
                blocks.add(Block.ThematicBreak.INSTANCE);
                i++;
            } else {
                MatchResult headingMatch2 = Regex.find$default(headingRegex, line, 0, 2, (Object) null);
                int i3 = 1;
                if (headingMatch2 != null) {
                    int level = ((String) headingMatch2.getGroupValues().get(1)).length();
                    String content = StringsKt.trimEnd(StringsKt.removeSuffix(StringsKt.trimEnd((String) headingMatch2.getGroupValues().get(2)).toString(), "#")).toString();
                    blocks.add(new Block.Heading(level, content));
                    i++;
                } else if (StringsKt.startsWith$default(StringsKt.trimStart(line).toString(), "> ", false, 2, (Object) null) || Intrinsics.areEqual(StringsKt.trimStart(line).toString(), ">")) {
                    List quoteLines = new ArrayList();
                    while (i < listLines.size() && (StringsKt.startsWith$default(StringsKt.trimStart(listLines.get(i)).toString(), "> ", false, 2, (Object) null) || Intrinsics.areEqual(StringsKt.trimStart(listLines.get(i)).toString(), ">"))) {
                        String ql = StringsKt.trimStart(listLines.get(i)).toString();
                        quoteLines.add(Intrinsics.areEqual(ql, ">") ? "" : StringsKt.removePrefix(ql, "> "));
                        i++;
                    }
                    blocks.add(new Block.Blockquote(parse(CollectionsKt.joinToString$default(quoteLines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))));
                    str2 = str2;
                } else if (i + 1 < listLines.size() && isTableSeparator(listLines.get(i + 1)) && (table = parseTable(listLines, i)) != null) {
                    blocks.add(table.getFirst());
                    i = ((Number) table.getSecond()).intValue();
                } else {
                    MatchResult bulletMatch = Regex.find$default(bulletItemRegex, line, 0, 2, (Object) null);
                    if (bulletMatch != null) {
                        List items = new ArrayList();
                        while (i < listLines.size() && (bm = Regex.find$default(bulletItemRegex, listLines.get(i), 0, i2, obj)) != null) {
                            String content2 = (String) bm.getGroupValues().get(i3);
                            items.add(parseListItem(content2));
                            i++;
                            while (true) {
                                if (i >= listLines.size()) {
                                    headingMatch = headingMatch2;
                                    break;
                                }
                                headingMatch = headingMatch2;
                                if (!StringsKt.startsWith$default(listLines.get(i), "  ", false, i2, obj) || bulletMarkerRegex.matches(listLines.get(i))) {
                                    break;
                                }
                                items.set(CollectionsKt.getLastIndex(items), ListItem.copy$default((ListItem) CollectionsKt.last(items), ((ListItem) CollectionsKt.last(items)).getContent() + "\n" + StringsKt.trimStart(listLines.get(i)).toString(), null, 2, null));
                                i++;
                                headingMatch2 = headingMatch;
                                i2 = 2;
                                obj = null;
                            }
                            headingMatch2 = headingMatch;
                            i3 = 1;
                            i2 = 2;
                            obj = null;
                        }
                        blocks.add(new Block.BulletList(items));
                    } else {
                        MatchResult numMatch = Regex.find$default(numberedItemRegex, line, 0, 2, (Object) null);
                        if (numMatch != null) {
                            Integer intOrNull = StringsKt.toIntOrNull((String) numMatch.getGroupValues().get(1));
                            int startNum = intOrNull != null ? intOrNull.intValue() : 1;
                            List items2 = new ArrayList();
                            while (i < listLines.size()) {
                                Boolean bool = null;
                                int i4 = 2;
                                MatchResult nm = Regex.find$default(numberedItemRegex, listLines.get(i), 0, 2, (Object) null);
                                if (nm == null) {
                                    break;
                                }
                                items2.add(new ListItem((String) nm.getGroupValues().get(2), bool, i4, bool));
                                i++;
                            }
                            blocks.add(new Block.NumberedList(startNum, items2));
                        } else {
                            MatchResult mediaMatch = Regex.find$default(standaloneImageRegex, line, 0, 2, (Object) null);
                            if (mediaMatch != null) {
                                String alt = (String) mediaMatch.getGroupValues().get(1);
                                String url = (String) mediaMatch.getGroupValues().get(2);
                                Block blk = mediaBlockFor(alt, url);
                                Log.d(str2, "media match: alt=\"" + alt + "\" url=" + url + " -> " + Reflection.getOrCreateKotlinClass(blk.getClass()).getSimpleName());
                                blocks.add(blk);
                                i++;
                            } else {
                                if (!StringsKt.contains$default(line, "![", false, 2, (Object) null) || !StringsKt.contains$default(line, "](", false, 2, (Object) null)) {
                                    c = 160;
                                } else {
                                    c = 160;
                                    Log.d(str2, "image-like line did NOT match standalone regex: " + StringsKt.take(line, 160));
                                }
                                if (StringsKt.isBlank(line)) {
                                    i++;
                                } else {
                                    List paraLines = CollectionsKt.mutableListOf(new String[]{line});
                                    i++;
                                    while (true) {
                                        if (i >= listLines.size()) {
                                            str = str2;
                                            break;
                                        }
                                        String pl = listLines.get(i);
                                        if (!StringsKt.isBlank(pl)) {
                                            MatchResult mediaMatch2 = mediaMatch;
                                            if (StringsKt.startsWith$default(StringsKt.trimStart(pl).toString(), "```", false, 2, (Object) null)) {
                                                str = str2;
                                                break;
                                            }
                                            str = str2;
                                            if (StringsKt.startsWith$default(StringsKt.trimStart(pl).toString(), "# ", false, 2, (Object) null) || StringsKt.startsWith$default(StringsKt.trimStart(pl).toString(), "> ", false, 2, (Object) null) || bulletStartRegex.containsMatchIn(pl) || numberedStartRegex.containsMatchIn(pl) || thematicBreakRegex.matches(pl) || standaloneImageRegex.containsMatchIn(pl)) {
                                                break;
                                            }
                                            paraLines.add(pl);
                                            i++;
                                            mediaMatch = mediaMatch2;
                                            str2 = str;
                                        } else {
                                            str = str2;
                                            break;
                                        }
                                    }
                                    blocks.add(new Block.Paragraph(CollectionsKt.joinToString$default(paraLines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
                                    str2 = str;
                                }
                            }
                        }
                    }
                }
            }
        }
        return blocks;
    }

    private final ListItem parseListItem(String content) {
        int i = 2;
        Boolean bool = null;
        if (StringsKt.startsWith$default(content, "[x] ", false, 2, (Object) null) || StringsKt.startsWith$default(content, "[X] ", false, 2, (Object) null)) {
            String strSubstring = content.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new ListItem(strSubstring, true);
        }
        if (StringsKt.startsWith$default(content, "[ ] ", false, 2, (Object) null)) {
            String strSubstring2 = content.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new ListItem(strSubstring2, false);
        }
        return new ListItem(content, bool, i, bool);
    }

    private final boolean isTableSeparator(String line) {
        String trimmed = StringsKt.trim(line).toString();
        if (!StringsKt.contains$default(trimmed, '-', false, 2, (Object) null)) {
            return false;
        }
        Iterable $this$filter$iv = StringsKt.split$default(trimmed, new char[]{'|'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable cells = (List) destination$iv$iv;
        Iterable $this$all$iv = cells;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$all$iv) {
            String it2 = (String) element$iv;
            if (!tableSeparatorCellRegex.matches(StringsKt.trim(it2).toString())) {
                return false;
            }
        }
        return true;
    }

    private final Pair<Block.Table, Integer> parseTable(List<String> lines, int startIdx) {
        Alignment alignment;
        String headerLine = lines.get(startIdx);
        String separatorLine = lines.get(startIdx + 1);
        List<String> listSplitTableRow = splitTableRow(headerLine);
        List<String> listSplitTableRow2 = splitTableRow(separatorLine);
        if (listSplitTableRow.isEmpty() || listSplitTableRow2.isEmpty()) {
            return null;
        }
        List<String> $this$map$iv = listSplitTableRow2;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String cell = (String) item$iv$iv;
            String trimmed = StringsKt.trim(cell).toString();
            String headerLine2 = headerLine;
            String separatorLine2 = separatorLine;
            if (StringsKt.startsWith$default(trimmed, ':', false, 2, (Object) null) && StringsKt.endsWith$default(trimmed, ':', false, 2, (Object) null)) {
                alignment = Alignment.CENTER;
            } else {
                alignment = StringsKt.endsWith$default(trimmed, ':', false, 2, (Object) null) ? Alignment.RIGHT : Alignment.LEFT;
            }
            destination$iv$iv.add(alignment);
            headerLine = headerLine2;
            separatorLine = separatorLine2;
        }
        List alignments = (List) destination$iv$iv;
        int i = startIdx + 2;
        List rows = new ArrayList();
        while (i < lines.size()) {
            String row = lines.get(i);
            if (StringsKt.isBlank(row) || !StringsKt.contains$default(row, '|', false, 2, (Object) null)) {
                break;
            }
            rows.add(splitTableRow(row));
            i++;
        }
        return TuplesKt.to(new Block.Table(listSplitTableRow, alignments, rows), Integer.valueOf(i));
    }

    private final List<String> splitTableRow(String line) {
        String trimmed = StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim(line).toString(), "|"), "|");
        if (!StringsKt.contains$default(trimmed, "](", false, 2, (Object) null)) {
            Iterable $this$map$iv = StringsKt.split$default(trimmed, new char[]{'|'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim(it).toString());
            }
            return (List) destination$iv$iv;
        }
        List cells = new ArrayList();
        StringBuilder current = new StringBuilder();
        int depth = 0;
        int length = trimmed.length();
        for (int i = 0; i < length; i++) {
            char ch = trimmed.charAt(i);
            if (ch == '(' && depth == 0) {
                depth++;
            } else if (ch == ')' && depth > 0) {
                depth--;
            }
            if (ch == '|' && depth == 0) {
                String string = current.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                cells.add(StringsKt.trim(string).toString());
                StringsKt.clear(current);
            } else {
                current.append(ch);
            }
        }
        String string2 = current.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        cells.add(StringsKt.trim(string2).toString());
        return cells;
    }

    private final Pair<String, List<MathSpan>> extractMath(String markdown) {
        boolean inFence;
        char fenceChar;
        char c;
        Integer end;
        Integer end2;
        Integer end3;
        Integer end4;
        List spans = new ArrayList();
        StringBuilder out = new StringBuilder();
        int n = markdown.length();
        int i = 0;
        boolean inFence2 = false;
        char fenceChar2 = '`';
        int fenceLen = 0;
        boolean[] codeMask = buildCodeMask(markdown);
        while (i < n) {
            if (!inFence2 && extractMath$atLineStart(markdown, i)) {
                char c2 = markdown.charAt(i);
                switch (c2) {
                    case '`':
                    case '~':
                        int fl = 0;
                        for (int j = i; j < n && markdown.charAt(j) == c2; j++) {
                            fl++;
                        }
                        if (fl >= 3) {
                            inFence2 = true;
                            fenceChar2 = c2;
                            fenceLen = fl;
                            while (i < n && markdown.charAt(i) != '\n') {
                                out.append(markdown.charAt(i));
                                i++;
                            }
                            if (i < n) {
                                out.append(markdown.charAt(i));
                                i++;
                            }
                        }
                        break;
                    default:
                        break;
                }
            }
            if (inFence2) {
                if (extractMath$atLineStart(markdown, i) && markdown.charAt(i) == fenceChar2) {
                    int fl2 = 0;
                    for (int j2 = i; j2 < n && markdown.charAt(j2) == fenceChar2; j2++) {
                        fl2++;
                    }
                    if (fl2 >= fenceLen) {
                        inFence2 = false;
                        while (i < n && markdown.charAt(i) != '\n') {
                            out.append(markdown.charAt(i));
                            i++;
                        }
                        if (i < n) {
                            out.append(markdown.charAt(i));
                            i++;
                        }
                    }
                }
                out.append(markdown.charAt(i));
                i++;
            } else if (markdown.charAt(i) == '`') {
                int run = 0;
                int j3 = i;
                while (j3 < n && markdown.charAt(j3) == '`') {
                    run++;
                    j3++;
                }
                int k = j3;
                boolean found = false;
                while (true) {
                    if (k > n - run) {
                        inFence = inFence2;
                        fenceChar = fenceChar2;
                    } else {
                        int match = 0;
                        while (true) {
                            if (k + match < n) {
                                inFence = inFence2;
                                c = '`';
                                if (markdown.charAt(k + match) == '`') {
                                    match++;
                                    inFence2 = inFence;
                                }
                            } else {
                                inFence = inFence2;
                                c = '`';
                            }
                        }
                        if (match == run) {
                            int idx = i;
                            int i2 = k + match;
                            while (idx < i2) {
                                char fenceChar3 = fenceChar2;
                                char fenceChar4 = markdown.charAt(idx);
                                out.append(fenceChar4);
                                idx++;
                                fenceChar2 = fenceChar3;
                            }
                            fenceChar = fenceChar2;
                            i = k + match;
                            found = true;
                        } else {
                            char fenceChar5 = fenceChar2;
                            k += match > 0 ? match : 1;
                            fenceChar2 = fenceChar5;
                            inFence2 = inFence;
                        }
                    }
                }
                if (found) {
                    fenceChar2 = fenceChar;
                    inFence2 = inFence;
                } else {
                    for (int idx2 = i; idx2 < j3; idx2++) {
                        out.append(markdown.charAt(idx2));
                    }
                    i = j3;
                    fenceChar2 = fenceChar;
                    inFence2 = inFence;
                }
            } else {
                boolean inFence3 = inFence2;
                char fenceChar6 = fenceChar2;
                if (markdown.charAt(i) == '\\' && i + 1 < n && markdown.charAt(i + 1) == '$') {
                    out.append(markdown.charAt(i));
                    out.append(markdown.charAt(i + 1));
                    i += 2;
                    fenceChar2 = fenceChar6;
                    inFence2 = inFence3;
                } else if (markdown.charAt(i) == '\\' && i + 1 < n && markdown.charAt(i + 1) == '[' && (end4 = findClose(markdown, i + 2, "\\]")) != null) {
                    String strSubstring = markdown.substring(i + 2, end4.intValue());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    spans.add(new MathSpan(makePlaceholder(spans.size()), stripBlockquoteMarkers(strSubstring), true));
                    out.append(((MathSpan) CollectionsKt.last(spans)).getPlaceholder());
                    i = end4.intValue() + 2;
                    fenceChar2 = fenceChar6;
                    inFence2 = inFence3;
                } else if (markdown.charAt(i) == '\\' && i + 1 < n && markdown.charAt(i + 1) == '(' && (end3 = findClose(markdown, i + 2, "\\)")) != null) {
                    String latex = markdown.substring(i + 2, end3.intValue());
                    Intrinsics.checkNotNullExpressionValue(latex, "substring(...)");
                    spans.add(new MathSpan(makePlaceholder(spans.size()), latex, false));
                    out.append(((MathSpan) CollectionsKt.last(spans)).getPlaceholder());
                    i = end3.intValue() + 2;
                    fenceChar2 = fenceChar6;
                    inFence2 = inFence3;
                } else {
                    if (markdown.charAt(i) == '$' && i + 1 < n && markdown.charAt(i + 1) == '$' && (end2 = findDoubleDollar(markdown, i + 2, codeMask)) != null) {
                        String strSubstring2 = markdown.substring(i + 2, end2.intValue());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        if (isPlausibleDisplayBody(strSubstring2)) {
                            String strSubstring3 = markdown.substring(i + 2, end2.intValue());
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            spans.add(new MathSpan(makePlaceholder(spans.size()), stripBlockquoteMarkers(strSubstring3), true));
                            out.append(((MathSpan) CollectionsKt.last(spans)).getPlaceholder());
                            i = end2.intValue() + 2;
                            fenceChar2 = fenceChar6;
                            inFence2 = inFence3;
                        }
                    }
                    if (markdown.charAt(i) == '$' && i + 1 < n && markdown.charAt(i + 1) != '$' && markdown.charAt(i + 1) != ' ' && !opensVariable(markdown, i) && (end = findSingleDollar(markdown, i + 1, codeMask)) != null) {
                        String latex2 = markdown.substring(i + 1, end.intValue());
                        Intrinsics.checkNotNullExpressionValue(latex2, "substring(...)");
                        if (looksLikeMath(latex2) && !isTablePipeArtifact(latex2)) {
                            spans.add(new MathSpan(makePlaceholder(spans.size()), latex2, false));
                            out.append(((MathSpan) CollectionsKt.last(spans)).getPlaceholder());
                            i = end.intValue() + 1;
                            fenceChar2 = fenceChar6;
                            inFence2 = inFence3;
                        }
                    }
                    out.append(markdown.charAt(i));
                    i++;
                    fenceChar2 = fenceChar6;
                    inFence2 = inFence3;
                }
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return TuplesKt.to(string, spans);
    }

    private static final boolean extractMath$atLineStart(String chars, int idx) {
        return idx == 0 || chars.charAt(idx + (-1)) == '\n' || chars.charAt(idx + (-1)) == '\r';
    }

    private final String makePlaceholder(int idx) {
        return "￼MATH" + idx + "￼";
    }

    private final String stripBlockquoteMarkers(String latex) {
        if (!StringsKt.contains$default(latex, '\n', false, 2, (Object) null)) {
            return latex;
        }
        List lines = CollectionsKt.toMutableList(StringsKt.split$default(latex, new String[]{"\n"}, false, 0, 6, (Object) null));
        boolean sawMarker = false;
        int size = lines.size();
        for (int idx = 1; idx < size; idx++) {
            String line = (String) lines.get(idx);
            int cursor = 0;
            while (cursor < line.length() && line.charAt(cursor) == ' ' && cursor < 3) {
                cursor++;
            }
            if (cursor < line.length()) {
                if (line.charAt(cursor) != '>') {
                    return latex;
                }
                sawMarker = true;
                int cursor2 = cursor + 1;
                if (cursor2 < line.length() && line.charAt(cursor2) == ' ') {
                    cursor2++;
                }
                String strSubstring = line.substring(cursor2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                lines.set(idx, strSubstring);
            }
        }
        return !sawMarker ? latex : CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final Integer findClose(String chars, int from, String close) {
        int n = chars.length();
        for (int i = from; i <= n - close.length(); i++) {
            boolean match = true;
            int length = close.length();
            for (int j = 0; j < length; j++) {
                if (chars.charAt(i + j) != close.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5 A[LOOP:5: B:70:0x00c3->B:71:0x00c5, LOOP_END] */
    private final boolean[] buildCodeMask(String chars) {
        int end;
        int idx;
        int n = chars.length();
        boolean[] mask = new boolean[n];
        int i = 0;
        boolean inFence = false;
        char fenceChar = '`';
        int fenceLen = 0;
        while (i < n) {
            if (!inFence && buildCodeMask$atLineStart$5(chars, i)) {
                char c = chars.charAt(i);
                switch (c) {
                    case '`':
                    case '~':
                        int fl = 0;
                        for (int j = i; j < n && chars.charAt(j) == c; j++) {
                            fl++;
                        }
                        if (fl >= 3) {
                            inFence = true;
                            fenceChar = c;
                            fenceLen = fl;
                            while (i < n && chars.charAt(i) != '\n') {
                                mask[i] = true;
                                i++;
                            }
                            if (i < n) {
                                mask[i] = true;
                                i++;
                            }
                        }
                        break;
                    default:
                        break;
                }
            }
            if (inFence) {
                if (buildCodeMask$atLineStart$5(chars, i) && chars.charAt(i) == fenceChar) {
                    int fl2 = 0;
                    for (int j2 = i; j2 < n && chars.charAt(j2) == fenceChar; j2++) {
                        fl2++;
                    }
                    if (fl2 >= fenceLen) {
                        inFence = false;
                        while (i < n && chars.charAt(i) != '\n') {
                            mask[i] = true;
                            i++;
                        }
                        if (i < n) {
                            mask[i] = true;
                            i++;
                        }
                    }
                }
                mask[i] = true;
                i++;
            } else if (chars.charAt(i) == '`') {
                int run = 0;
                int j3 = i;
                while (j3 < n && chars.charAt(j3) == '`') {
                    run++;
                    j3++;
                }
                int k = j3;
                int closed = -1;
                while (k < n) {
                    if (chars.charAt(k) == '`') {
                        int r2 = 0;
                        int m = k;
                        while (m < n && chars.charAt(m) == '`') {
                            r2++;
                            m++;
                        }
                        if (r2 != run) {
                            k = m;
                        } else {
                            closed = m;
                            if (closed > 0) {
                                end = closed;
                            } else {
                                end = j3;
                            }
                            for (idx = i; idx < end; idx++) {
                                mask[idx] = true;
                            }
                            i = end;
                        }
                    } else {
                        k++;
                    }
                }
                if (closed > 0) {
                    end = closed;
                } else {
                    end = j3;
                }
                while (idx < end) {
                    mask[idx] = true;
                }
                i = end;
            } else {
                i++;
            }
        }
        return mask;
    }

    private static final boolean buildCodeMask$atLineStart$5(String $chars, int idx) {
        return idx == 0 || $chars.charAt(idx + (-1)) == '\n' || $chars.charAt(idx + (-1)) == '\r';
    }

    private final boolean isPlausibleDisplayBody(String body) {
        if (!StringsKt.contains$default(body, '\n', false, 2, (Object) null)) {
            return true;
        }
        if (blankLineRegex.containsMatchIn(body)) {
            return false;
        }
        if (trailingNewlineRegex.containsMatchIn(body)) {
            return true;
        }
        String $this$any$iv = body;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            char it = (element$iv == '\\' || element$iv == '^' || element$iv == '_' || element$iv == '{' || element$iv == '}') ? (char) 1 : (char) 0;
            if (it != 0) {
                return true;
            }
        }
        return false;
    }

    private final Integer findDoubleDollar(String chars, int from, boolean[] codeMask) {
        int n = chars.length();
        for (int i = from; i < n - 1; i++) {
            if (chars.charAt(i) == '$' && chars.charAt(i + 1) == '$' && (codeMask == null || !codeMask[i])) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    private final Integer findSingleDollar(String chars, int from, boolean[] codeMask) {
        int n = chars.length();
        int i = from;
        while (i < n) {
            if (chars.charAt(i) != '\\' || i + 1 >= n) {
                boolean plainDollar = chars.charAt(i) == '$' && (codeMask == null || !codeMask[i]);
                if (plainDollar && startsAmountOrVariable(chars, i)) {
                    return null;
                }
                if (plainDollar && (i == 0 || chars.charAt(i - 1) != ' ')) {
                    return Integer.valueOf(i);
                }
                if ((plainDollar && from < n && isAsciiDigit(chars.charAt(from))) || chars.charAt(i) == '\n') {
                    return null;
                }
                i++;
            } else {
                i += 2;
            }
        }
        return null;
    }

    private final boolean isAsciiDigit(char c) {
        return '0' <= c && c < ':';
    }

    private final boolean isAsciiUpper(char c) {
        return 'A' <= c && c < '[';
    }

    private final boolean isAsciiLower(char c) {
        return 'a' <= c && c < '{';
    }

    private final int variableNameLength(String chars, int from) {
        int n = chars.length();
        if (!variableNameLength$upper(n, chars, from)) {
            return 0;
        }
        int len = 1;
        while (variableNameLength$part(n, chars, from + len)) {
            len++;
        }
        if (len < 2) {
            return 0;
        }
        while (true) {
            if (from + len >= n || chars.charAt(from + len) != '_' || !variableNameLength$upper(n, chars, from + len + 1)) {
                break;
            }
            len += 2;
            while (variableNameLength$part(n, chars, from + len)) {
                len++;
            }
        }
        boolean continued = from + len < n && isAsciiLower(chars.charAt(from + len));
        boolean subscripted = from + len < n && chars.charAt(from + len) == '_';
        if (continued || subscripted) {
            return 0;
        }
        return len;
    }

    private static final boolean variableNameLength$upper(int n, String $chars, int i) {
        return i < n && INSTANCE.isAsciiUpper($chars.charAt(i));
    }

    private static final boolean variableNameLength$part(int n, String $chars, int i) {
        return i < n && (INSTANCE.isAsciiUpper($chars.charAt(i)) || INSTANCE.isAsciiDigit($chars.charAt(i)));
    }

    private final boolean isBracedVariable(String chars, int from) {
        int n = chars.length();
        if (from >= n || chars.charAt(from) != '{') {
            return false;
        }
        int name = 0;
        while (from + 1 + name < n) {
            char c = chars.charAt(from + 1 + name);
            if (!('a' <= c && c < '{') && !isAsciiUpper(c) && !isAsciiDigit(c) && c != '_') {
                break;
            }
            name++;
        }
        if (name == 0 || isAsciiDigit(chars.charAt(from + 1)) || from + 1 + name >= n || chars.charAt(from + 1 + name) != '}') {
            return false;
        }
        int after = from + 2 + name;
        return after >= n || !(chars.charAt(after) == '^' || chars.charAt(after) == '_');
    }

    private final boolean startsAmountOrVariable(String chars, int at) {
        return (at + 1 < chars.length() && isAsciiDigit(chars.charAt(at + 1))) || isBracedVariable(chars, at + 1) || variableNameLength(chars, at + 1) > 0;
    }

    private final boolean opensVariable(String chars, int at) {
        int n = chars.length();
        if (isBracedVariable(chars, at + 1)) {
            return true;
        }
        int len = variableNameLength(chars, at + 1);
        if (len == 0) {
            return false;
        }
        int after = at + 1 + len;
        if (after >= n) {
            return true;
        }
        char c = chars.charAt(after);
        switch (c) {
            case '\n':
            case '\r':
                return true;
            default:
                if (StringsKt.contains$default("/:;,.\"')]", c, false, 2, (Object) null)) {
                    return true;
                }
                switch (c) {
                    case '\t':
                    case AndroidScreen.MAX_USER_TAPS /* 32 */:
                        int k = after;
                        while (k < n && (chars.charAt(k) == ' ' || chars.charAt(k) == '\t')) {
                            k++;
                        }
                        return k >= n || Character.isLetterOrDigit(chars.charAt(k)) || chars.charAt(k) == '\n' || chars.charAt(k) == '\r';
                    default:
                        return false;
                }
        }
    }

    private final boolean looksLikeMath(String content) {
        boolean z;
        if (content.length() == 0) {
            return false;
        }
        char[] mathChars = {'\\', '^', '_', '{', '}', 8747, 8721, 8719, 8730, '+', '-', '=', '<', '>'};
        int length = content.length();
        for (int i = 0; i < length; i++) {
            char c = content.charAt(i);
            if (ArraysKt.contains(mathChars, c)) {
                return true;
            }
        }
        if (Character.isDigit(content.charAt(0)) || CharsKt.isWhitespace(StringsKt.first(content)) || CharsKt.isWhitespace(StringsKt.last(content))) {
            return false;
        }
        if (content.length() <= 30) {
            String $this$all$iv = content;
            int i2 = 0;
            while (true) {
                if (i2 < $this$all$iv.length()) {
                    char element$iv = $this$all$iv.charAt(i2);
                    if (!Character.isLetterOrDigit(element$iv)) {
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
                return true;
            }
        }
        return content.length() > 2;
    }

    private final boolean isTablePipeArtifact(String content) {
        int bare = 0;
        int idx = 0;
        int length = content.length();
        while (true) {
            boolean nextIsSpace = false;
            if (idx < length) {
                if (content.charAt(idx) == '|' && (idx <= 0 || content.charAt(idx - 1) != '\\')) {
                    bare++;
                    boolean prevIsSpace = idx > 0 && CharsKt.isWhitespace(content.charAt(idx + (-1)));
                    if (idx + 1 < content.length() && CharsKt.isWhitespace(content.charAt(idx + 1))) {
                        nextIsSpace = true;
                    }
                    if (prevIsSpace || nextIsSpace) {
                        return true;
                    }
                }
                idx++;
            } else {
                int idx2 = bare % 2;
                return idx2 == 1;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final List<Block> restoreMath(List<? extends Block> blocks, List<MathSpan> spans) throws NoWhenBranchMatchedException {
        if (spans.isEmpty()) {
            return blocks;
        }
        List<MathSpan> $this$associateBy$iv = spans;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            MathSpan it = (MathSpan) element$iv$iv;
            destination$iv$iv.put(it.getPlaceholder(), element$iv$iv);
        }
        List<? extends Block> $this$flatMap$iv = blocks;
        Collection destination$iv$iv2 = new ArrayList();
        for (Block it2 : $this$flatMap$iv) {
            Iterable list$iv$iv = INSTANCE.restoreBlock(it2, destination$iv$iv);
            CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<Block> restoreBlock(Block block, Map<String, MathSpan> map) throws NoWhenBranchMatchedException {
        if (block instanceof Block.Paragraph) {
            return restoreParagraph(((Block.Paragraph) block).getContent(), map);
        }
        if (block instanceof Block.Heading) {
            return CollectionsKt.listOf(block);
        }
        if (!(block instanceof Block.Blockquote)) {
            if (!(block instanceof Block.BulletList) && !(block instanceof Block.NumberedList) && !(block instanceof Block.Table) && !(block instanceof Block.CodeBlock) && !(block instanceof Block.MathBlock) && !(block instanceof Block.ThematicBreak) && !(block instanceof Block.Image) && !(block instanceof Block.Video) && !(block instanceof Block.Audio)) {
                throw new NoWhenBranchMatchedException();
            }
            return CollectionsKt.listOf(block);
        }
        Iterable $this$flatMap$iv = ((Block.Blockquote) block).getBlocks();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$flatMap$iv) {
            Block it = (Block) element$iv$iv;
            Iterable list$iv$iv = INSTANCE.restoreBlock(it, map);
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
        }
        return CollectionsKt.listOf(new Block.Blockquote((List) destination$iv$iv));
    }

    private final List<Block> restoreParagraph(String content, Map<String, MathSpan> map) {
        if (!StringsKt.contains$default(content, ORC, false, 2, (Object) null)) {
            return CollectionsKt.listOf(new Block.Paragraph(content));
        }
        List out = new ArrayList();
        StringBuilder buf = new StringBuilder();
        Regex regex = mathPlaceholderRegex;
        int lastEnd = 0;
        for (MatchResult match : Regex.findAll$default(regex, content, 0, 2, (Object) null)) {
            String full = match.getValue();
            MathSpan span = map.get(full);
            if (span != null) {
                if (match.getRange().getFirst() > lastEnd) {
                    buf.append((CharSequence) content, lastEnd, match.getRange().getFirst());
                }
                if (span.isBlock()) {
                    if (!StringsKt.isBlank(buf)) {
                        String string = buf.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        out.add(new Block.Paragraph(StringsKt.trimEnd(string).toString()));
                    }
                    StringsKt.clear(buf);
                    Boolean.valueOf(out.add(new Block.MathBlock(span.getLatex())));
                } else {
                    buf.append(full);
                }
                lastEnd = match.getRange().getLast() + 1;
            }
        }
        if (lastEnd < content.length()) {
            buf.append((CharSequence) content, lastEnd, content.length());
        }
        if (!StringsKt.isBlank(buf)) {
            String string2 = buf.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            out.add(new Block.Paragraph(StringsKt.trimEnd(string2).toString()));
        }
        return out.isEmpty() ? CollectionsKt.listOf(new Block.Paragraph(content)) : out;
    }
}
