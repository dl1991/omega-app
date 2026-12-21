package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionMemorySheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/MemorySheetMode;", "", "<init>", "()V", "List", "AutoFile", "Write", "Get", "Lcom/openminis/app/ui/chat/MemorySheetMode$AutoFile;", "Lcom/openminis/app/ui/chat/MemorySheetMode$Get;", "Lcom/openminis/app/ui/chat/MemorySheetMode$List;", "Lcom/openminis/app/ui/chat/MemorySheetMode$Write;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class MemorySheetMode {
    public /* synthetic */ MemorySheetMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/MemorySheetMode$List;", "Lcom/openminis/app/ui/chat/MemorySheetMode;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class List extends MemorySheetMode {
        public static final int $stable = 0;
        public static final List INSTANCE = new List();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof List)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1357731773;
        }

        public String toString() {
            return "List";
        }

        private List() {
            super(null);
        }
    }

    private MemorySheetMode() {
    }

    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/chat/MemorySheetMode$AutoFile;", "Lcom/openminis/app/ui/chat/MemorySheetMode;", HintConstants.AUTOFILL_HINT_NAME, "", "content", "editable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getName", "()Ljava/lang/String;", "getContent", "getEditable", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AutoFile extends MemorySheetMode {
        public static final int $stable = 0;
        private final String content;
        private final boolean editable;
        private final String name;

        public static /* synthetic */ AutoFile copy$default(AutoFile autoFile, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = autoFile.name;
            }
            if ((i & 2) != 0) {
                str2 = autoFile.content;
            }
            if ((i & 4) != 0) {
                z = autoFile.editable;
            }
            return autoFile.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getEditable() {
            return this.editable;
        }

        public final AutoFile copy(String name, String content, boolean editable) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(content, "content");
            return new AutoFile(name, content, editable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AutoFile)) {
                return false;
            }
            AutoFile autoFile = (AutoFile) other;
            return Intrinsics.areEqual(this.name, autoFile.name) && Intrinsics.areEqual(this.content, autoFile.content) && this.editable == autoFile.editable;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.editable);
        }

        public String toString() {
            return "AutoFile(name=" + this.name + ", content=" + this.content + ", editable=" + this.editable + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AutoFile(String name, String content, boolean editable) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(content, "content");
            this.name = name;
            this.content = content;
            this.editable = editable;
        }

        public final String getContent() {
            return this.content;
        }

        public final boolean getEditable() {
            return this.editable;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/MemorySheetMode$Write;", "Lcom/openminis/app/ui/chat/MemorySheetMode;", "record", "Lcom/openminis/app/ui/chat/MemoryToolRecord;", "<init>", "(Lcom/openminis/app/ui/chat/MemoryToolRecord;)V", "getRecord", "()Lcom/openminis/app/ui/chat/MemoryToolRecord;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Write extends MemorySheetMode {
        public static final int $stable = 0;
        private final MemoryToolRecord record;

        public static /* synthetic */ Write copy$default(Write write, MemoryToolRecord memoryToolRecord, int i, Object obj) {
            if ((i & 1) != 0) {
                memoryToolRecord = write.record;
            }
            return write.copy(memoryToolRecord);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemoryToolRecord getRecord() {
            return this.record;
        }

        public final Write copy(MemoryToolRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            return new Write(record);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Write) && Intrinsics.areEqual(this.record, ((Write) other).record);
        }

        public int hashCode() {
            return this.record.hashCode();
        }

        public String toString() {
            return "Write(record=" + this.record + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Write(MemoryToolRecord record) {
            super(null);
            Intrinsics.checkNotNullParameter(record, "record");
            this.record = record;
        }

        public final MemoryToolRecord getRecord() {
            return this.record;
        }
    }

    /* JADX INFO: compiled from: SessionMemorySheet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/MemorySheetMode$Get;", "Lcom/openminis/app/ui/chat/MemorySheetMode;", "record", "Lcom/openminis/app/ui/chat/MemoryToolRecord;", "<init>", "(Lcom/openminis/app/ui/chat/MemoryToolRecord;)V", "getRecord", "()Lcom/openminis/app/ui/chat/MemoryToolRecord;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Get extends MemorySheetMode {
        public static final int $stable = 0;
        private final MemoryToolRecord record;

        public static /* synthetic */ Get copy$default(Get get, MemoryToolRecord memoryToolRecord, int i, Object obj) {
            if ((i & 1) != 0) {
                memoryToolRecord = get.record;
            }
            return get.copy(memoryToolRecord);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MemoryToolRecord getRecord() {
            return this.record;
        }

        public final Get copy(MemoryToolRecord record) {
            Intrinsics.checkNotNullParameter(record, "record");
            return new Get(record);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Get) && Intrinsics.areEqual(this.record, ((Get) other).record);
        }

        public int hashCode() {
            return this.record.hashCode();
        }

        public String toString() {
            return "Get(record=" + this.record + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Get(MemoryToolRecord record) {
            super(null);
            Intrinsics.checkNotNullParameter(record, "record");
            this.record = record;
        }

        public final MemoryToolRecord getRecord() {
            return this.record;
        }
    }
}
