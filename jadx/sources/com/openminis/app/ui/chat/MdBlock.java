package com.openminis.app.ui.chat;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\r\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\r\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock;", "", "raw", "", "<init>", "(Ljava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "Paragraph", "Heading", "CodeBlock", "BlockQuote", "UnorderedList", "OrderedList", "TaskList", "HorizontalRule", "Table", "Image", "Video", "Audio", "MathDisplay", "Lcom/openminis/app/ui/chat/MdBlock$Audio;", "Lcom/openminis/app/ui/chat/MdBlock$BlockQuote;", "Lcom/openminis/app/ui/chat/MdBlock$CodeBlock;", "Lcom/openminis/app/ui/chat/MdBlock$Heading;", "Lcom/openminis/app/ui/chat/MdBlock$HorizontalRule;", "Lcom/openminis/app/ui/chat/MdBlock$Image;", "Lcom/openminis/app/ui/chat/MdBlock$MathDisplay;", "Lcom/openminis/app/ui/chat/MdBlock$OrderedList;", "Lcom/openminis/app/ui/chat/MdBlock$Paragraph;", "Lcom/openminis/app/ui/chat/MdBlock$Table;", "Lcom/openminis/app/ui/chat/MdBlock$TaskList;", "Lcom/openminis/app/ui/chat/MdBlock$UnorderedList;", "Lcom/openminis/app/ui/chat/MdBlock$Video;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class MdBlock {
    private final String raw;

    public /* synthetic */ MdBlock(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Paragraph;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Paragraph extends MdBlock {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Paragraph(String raw) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
        }
    }

    private MdBlock(String raw) {
        this.raw = raw;
    }

    public final String getRaw() {
        return this.raw;
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Heading;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "level", "", "text", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLevel", "()I", "getText", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Heading extends MdBlock {
        public static final int $stable = 0;
        private final int level;
        private final String text;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Heading(String raw, int level, String text) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(text, "text");
            this.level = level;
            this.text = text;
        }

        public final int getLevel() {
            return this.level;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$CodeBlock;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "language", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLanguage", "()Ljava/lang/String;", "getCode", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CodeBlock extends MdBlock {
        public static final int $stable = 0;
        private final String code;
        private final String language;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CodeBlock(String raw, String language, String code) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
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

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$BlockQuote;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "innerBlocks", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getInnerBlocks", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BlockQuote extends MdBlock {
        public static final int $stable = 8;
        private final List<MdBlock> innerBlocks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BlockQuote(String raw, List<? extends MdBlock> innerBlocks) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(innerBlocks, "innerBlocks");
            this.innerBlocks = innerBlocks;
        }

        public final List<MdBlock> getInnerBlocks() {
            return this.innerBlocks;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$UnorderedList;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "items", "", "Lcom/openminis/app/ui/chat/ListItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UnorderedList extends MdBlock {
        public static final int $stable = 8;
        private final List<ListItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnorderedList(String raw, List<ListItem> items) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        public final List<ListItem> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$OrderedList;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "items", "", "Lcom/openminis/app/ui/chat/ListItem;", "startNum", "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getItems", "()Ljava/util/List;", "getStartNum", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OrderedList extends MdBlock {
        public static final int $stable = 8;
        private final List<ListItem> items;
        private final int startNum;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderedList(String raw, List<ListItem> items, int startNum) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            this.startNum = startNum;
        }

        public /* synthetic */ OrderedList(String str, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i2 & 4) != 0 ? 1 : i);
        }

        public final List<ListItem> getItems() {
            return this.items;
        }

        public final int getStartNum() {
            return this.startNum;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$TaskList;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "items", "", "Lcom/openminis/app/ui/chat/TaskItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TaskList extends MdBlock {
        public static final int $stable = 8;
        private final List<TaskItem> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskList(String raw, List<TaskItem> items) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        public final List<TaskItem> getItems() {
            return this.items;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$HorizontalRule;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class HorizontalRule extends MdBlock {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalRule(String raw) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Table;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "headers", "", "rows", "alignments", "Lcom/openminis/app/ui/chat/MdTableAlign;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "getRows", "getAlignments", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Table extends MdBlock {
        public static final int $stable = 8;
        private final List<MdTableAlign> alignments;
        private final List<String> headers;
        private final List<List<String>> rows;

        public /* synthetic */ Table(String str, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, list2, (i & 8) != 0 ? CollectionsKt.emptyList() : list3);
        }

        public final List<String> getHeaders() {
            return this.headers;
        }

        public final List<List<String>> getRows() {
            return this.rows;
        }

        public final List<MdTableAlign> getAlignments() {
            return this.alignments;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Table(String raw, List<String> headers, List<? extends List<String>> rows, List<? extends MdTableAlign> alignments) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(rows, "rows");
            Intrinsics.checkNotNullParameter(alignments, "alignments");
            this.headers = headers;
            this.rows = rows;
            this.alignments = alignments;
        }
    }

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Image;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "alt", ImagesContract.URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Image extends MdBlock {
        public static final int $stable = 0;
        private final String alt;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(String raw, String alt, String url) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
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

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Video;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "alt", ImagesContract.URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Video extends MdBlock {
        public static final int $stable = 0;
        private final String alt;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Video(String raw, String alt, String url) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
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

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$Audio;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "alt", ImagesContract.URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlt", "()Ljava/lang/String;", "getUrl", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Audio extends MdBlock {
        public static final int $stable = 0;
        private final String alt;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Audio(String raw, String alt, String url) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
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

    /* JADX INFO: compiled from: StreamingMarkdownText.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/ui/chat/MdBlock$MathDisplay;", "Lcom/openminis/app/ui/chat/MdBlock;", "raw", "", "latex", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLatex", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MathDisplay extends MdBlock {
        public static final int $stable = 0;
        private final String latex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MathDisplay(String raw, String latex) {
            super(raw, null);
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(latex, "latex");
            this.latex = latex;
        }

        public final String getLatex() {
            return this.latex;
        }
    }
}
