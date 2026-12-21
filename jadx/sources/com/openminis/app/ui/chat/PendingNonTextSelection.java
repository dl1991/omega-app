package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreenHelpers.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/PendingNonTextSelection;", "", "<init>", "()V", "modelDisplayName", "", "getModelDisplayName", "()Ljava/lang/String;", "modalityLabel", "getModalityLabel", "Group", "GroupEntry", "Entry", "Lcom/openminis/app/ui/chat/PendingNonTextSelection$Entry;", "Lcom/openminis/app/ui/chat/PendingNonTextSelection$Group;", "Lcom/openminis/app/ui/chat/PendingNonTextSelection$GroupEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PendingNonTextSelection {
    public static final int $stable = 0;

    public /* synthetic */ PendingNonTextSelection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getModalityLabel();

    public abstract String getModelDisplayName();

    private PendingNonTextSelection() {
    }

    /* JADX INFO: compiled from: ChatScreenHelpers.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/PendingNonTextSelection$Group;", "Lcom/openminis/app/ui/chat/PendingNonTextSelection;", "groupId", "", "modelDisplayName", "modalityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getModelDisplayName", "getModalityLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group extends PendingNonTextSelection {
        public static final int $stable = 0;
        private final String groupId;
        private final String modalityLabel;
        private final String modelDisplayName;

        public static /* synthetic */ Group copy$default(Group group, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = group.groupId;
            }
            if ((i & 2) != 0) {
                str2 = group.modelDisplayName;
            }
            if ((i & 4) != 0) {
                str3 = group.modalityLabel;
            }
            return group.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelDisplayName() {
            return this.modelDisplayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModalityLabel() {
            return this.modalityLabel;
        }

        public final Group copy(String groupId, String modelDisplayName, String modalityLabel) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            return new Group(groupId, modelDisplayName, modalityLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.groupId, group.groupId) && Intrinsics.areEqual(this.modelDisplayName, group.modelDisplayName) && Intrinsics.areEqual(this.modalityLabel, group.modalityLabel);
        }

        public int hashCode() {
            return (((this.groupId.hashCode() * 31) + this.modelDisplayName.hashCode()) * 31) + this.modalityLabel.hashCode();
        }

        public String toString() {
            return "Group(groupId=" + this.groupId + ", modelDisplayName=" + this.modelDisplayName + ", modalityLabel=" + this.modalityLabel + ")";
        }

        public final String getGroupId() {
            return this.groupId;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModelDisplayName() {
            return this.modelDisplayName;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModalityLabel() {
            return this.modalityLabel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Group(String groupId, String modelDisplayName, String modalityLabel) {
            super(null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            this.groupId = groupId;
            this.modelDisplayName = modelDisplayName;
            this.modalityLabel = modalityLabel;
        }
    }

    /* JADX INFO: compiled from: ChatScreenHelpers.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/ui/chat/PendingNonTextSelection$GroupEntry;", "Lcom/openminis/app/ui/chat/PendingNonTextSelection;", "groupId", "", "entryId", "modelDisplayName", "modalityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getEntryId", "getModelDisplayName", "getModalityLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GroupEntry extends PendingNonTextSelection {
        public static final int $stable = 0;
        private final String entryId;
        private final String groupId;
        private final String modalityLabel;
        private final String modelDisplayName;

        public static /* synthetic */ GroupEntry copy$default(GroupEntry groupEntry, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupEntry.groupId;
            }
            if ((i & 2) != 0) {
                str2 = groupEntry.entryId;
            }
            if ((i & 4) != 0) {
                str3 = groupEntry.modelDisplayName;
            }
            if ((i & 8) != 0) {
                str4 = groupEntry.modalityLabel;
            }
            return groupEntry.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModelDisplayName() {
            return this.modelDisplayName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModalityLabel() {
            return this.modalityLabel;
        }

        public final GroupEntry copy(String groupId, String entryId, String modelDisplayName, String modalityLabel) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            return new GroupEntry(groupId, entryId, modelDisplayName, modalityLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupEntry)) {
                return false;
            }
            GroupEntry groupEntry = (GroupEntry) other;
            return Intrinsics.areEqual(this.groupId, groupEntry.groupId) && Intrinsics.areEqual(this.entryId, groupEntry.entryId) && Intrinsics.areEqual(this.modelDisplayName, groupEntry.modelDisplayName) && Intrinsics.areEqual(this.modalityLabel, groupEntry.modalityLabel);
        }

        public int hashCode() {
            return (((((this.groupId.hashCode() * 31) + this.entryId.hashCode()) * 31) + this.modelDisplayName.hashCode()) * 31) + this.modalityLabel.hashCode();
        }

        public String toString() {
            return "GroupEntry(groupId=" + this.groupId + ", entryId=" + this.entryId + ", modelDisplayName=" + this.modelDisplayName + ", modalityLabel=" + this.modalityLabel + ")";
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getEntryId() {
            return this.entryId;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModelDisplayName() {
            return this.modelDisplayName;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModalityLabel() {
            return this.modalityLabel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupEntry(String groupId, String entryId, String modelDisplayName, String modalityLabel) {
            super(null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            this.groupId = groupId;
            this.entryId = entryId;
            this.modelDisplayName = modelDisplayName;
            this.modalityLabel = modalityLabel;
        }
    }

    /* JADX INFO: compiled from: ChatScreenHelpers.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/PendingNonTextSelection$Entry;", "Lcom/openminis/app/ui/chat/PendingNonTextSelection;", "entryId", "", "modelDisplayName", "modalityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntryId", "()Ljava/lang/String;", "getModelDisplayName", "getModalityLabel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry extends PendingNonTextSelection {
        public static final int $stable = 0;
        private final String entryId;
        private final String modalityLabel;
        private final String modelDisplayName;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.entryId;
            }
            if ((i & 2) != 0) {
                str2 = entry.modelDisplayName;
            }
            if ((i & 4) != 0) {
                str3 = entry.modalityLabel;
            }
            return entry.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelDisplayName() {
            return this.modelDisplayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getModalityLabel() {
            return this.modalityLabel;
        }

        public final Entry copy(String entryId, String modelDisplayName, String modalityLabel) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            return new Entry(entryId, modelDisplayName, modalityLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.entryId, entry.entryId) && Intrinsics.areEqual(this.modelDisplayName, entry.modelDisplayName) && Intrinsics.areEqual(this.modalityLabel, entry.modalityLabel);
        }

        public int hashCode() {
            return (((this.entryId.hashCode() * 31) + this.modelDisplayName.hashCode()) * 31) + this.modalityLabel.hashCode();
        }

        public String toString() {
            return "Entry(entryId=" + this.entryId + ", modelDisplayName=" + this.modelDisplayName + ", modalityLabel=" + this.modalityLabel + ")";
        }

        public final String getEntryId() {
            return this.entryId;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModelDisplayName() {
            return this.modelDisplayName;
        }

        @Override // com.openminis.app.ui.chat.PendingNonTextSelection
        public String getModalityLabel() {
            return this.modalityLabel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Entry(String entryId, String modelDisplayName, String modalityLabel) {
            super(null);
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelDisplayName, "modelDisplayName");
            Intrinsics.checkNotNullParameter(modalityLabel, "modalityLabel");
            this.entryId = entryId;
            this.modelDisplayName = modelDisplayName;
            this.modalityLabel = modalityLabel;
        }
    }
}
