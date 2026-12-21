package com.openminis.app.ui.chat;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingMarkdownText.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ParsedTable;", "", "headers", "", "", "rows", "alignments", "Lcom/openminis/app/ui/chat/MdTableAlign;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getHeaders", "()Ljava/util/List;", "getRows", "getAlignments", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParsedTable {
    public static final int $stable = 8;
    private final List<MdTableAlign> alignments;
    private final List<String> headers;
    private final List<List<String>> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public ParsedTable(List<String> headers, List<? extends List<String>> rows, List<? extends MdTableAlign> alignments) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(alignments, "alignments");
        this.headers = headers;
        this.rows = rows;
        this.alignments = alignments;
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
}
