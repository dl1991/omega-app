package com.openminis.app.ui.chat;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionMemorySheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/ui/chat/MemoryToolRecord;", "", ChatSearchUnits.TITLE, "", "isWrite", "", "preview", "output", "writtenContent", "keywords", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "()Z", "getPreview", "getOutput", "getWrittenContent", "getKeywords", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MemoryToolRecord {
    public static final int $stable = 0;
    private final boolean isWrite;
    private final String keywords;
    private final String output;
    private final String preview;
    private final String title;
    private final String writtenContent;

    public static /* synthetic */ MemoryToolRecord copy$default(MemoryToolRecord memoryToolRecord, String str, boolean z, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryToolRecord.title;
        }
        if ((i & 2) != 0) {
            z = memoryToolRecord.isWrite;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            str2 = memoryToolRecord.preview;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = memoryToolRecord.output;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = memoryToolRecord.writtenContent;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = memoryToolRecord.keywords;
        }
        return memoryToolRecord.copy(str, z2, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsWrite() {
        return this.isWrite;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWrittenContent() {
        return this.writtenContent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeywords() {
        return this.keywords;
    }

    public final MemoryToolRecord copy(String title, boolean isWrite, String preview, String output, String writtenContent, String keywords) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(output, "output");
        return new MemoryToolRecord(title, isWrite, preview, output, writtenContent, keywords);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryToolRecord)) {
            return false;
        }
        MemoryToolRecord memoryToolRecord = (MemoryToolRecord) other;
        return Intrinsics.areEqual(this.title, memoryToolRecord.title) && this.isWrite == memoryToolRecord.isWrite && Intrinsics.areEqual(this.preview, memoryToolRecord.preview) && Intrinsics.areEqual(this.output, memoryToolRecord.output) && Intrinsics.areEqual(this.writtenContent, memoryToolRecord.writtenContent) && Intrinsics.areEqual(this.keywords, memoryToolRecord.keywords);
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + Boolean.hashCode(this.isWrite)) * 31) + this.preview.hashCode()) * 31) + this.output.hashCode()) * 31) + (this.writtenContent == null ? 0 : this.writtenContent.hashCode())) * 31) + (this.keywords != null ? this.keywords.hashCode() : 0);
    }

    public String toString() {
        return "MemoryToolRecord(title=" + this.title + ", isWrite=" + this.isWrite + ", preview=" + this.preview + ", output=" + this.output + ", writtenContent=" + this.writtenContent + ", keywords=" + this.keywords + ")";
    }

    public MemoryToolRecord(String title, boolean isWrite, String preview, String output, String writtenContent, String keywords) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(preview, "preview");
        Intrinsics.checkNotNullParameter(output, "output");
        this.title = title;
        this.isWrite = isWrite;
        this.preview = preview;
        this.output = output;
        this.writtenContent = writtenContent;
        this.keywords = keywords;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MemoryToolRecord(String str, boolean z, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        if ((i & 16) == 0) {
            str6 = str4;
        } else {
            str6 = null;
        }
        if ((i & 32) == 0) {
            str7 = str5;
        } else {
            str7 = null;
        }
        this(str, z, str2, str3, str6, str7);
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isWrite() {
        return this.isWrite;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getOutput() {
        return this.output;
    }

    public final String getWrittenContent() {
        return this.writtenContent;
    }

    public final String getKeywords() {
        return this.keywords;
    }
}
