package com.openminis.app.ui.glass;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentItems.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/glass/RecentItem;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", ChatSearchUnits.TITLE, "getTitle", "updatedAt", "", "getUpdatedAt", "()J", "Chat", "Group", "Lcom/openminis/app/ui/glass/RecentItem$Chat;", "Lcom/openminis/app/ui/glass/RecentItem$Group;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RecentItem {
    public static final int $stable = 0;

    public /* synthetic */ RecentItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getId();

    public abstract String getTitle();

    public abstract long getUpdatedAt();

    private RecentItem() {
    }

    /* JADX INFO: compiled from: RecentItems.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/glass/RecentItem$Chat;", "Lcom/openminis/app/ui/glass/RecentItem;", "id", "", ChatSearchUnits.TITLE, "updatedAt", "", "pinned", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "getPinned", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Chat extends RecentItem {
        public static final int $stable = 0;
        private final String id;
        private final boolean pinned;
        private final String title;
        private final long updatedAt;

        public static /* synthetic */ Chat copy$default(Chat chat, String str, String str2, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chat.id;
            }
            if ((i & 2) != 0) {
                str2 = chat.title;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                j = chat.updatedAt;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                z = chat.pinned;
            }
            return chat.copy(str, str3, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPinned() {
            return this.pinned;
        }

        public final Chat copy(String id, String title, long updatedAt, boolean pinned) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Chat(id, title, updatedAt, pinned);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chat)) {
                return false;
            }
            Chat chat = (Chat) other;
            return Intrinsics.areEqual(this.id, chat.id) && Intrinsics.areEqual(this.title, chat.title) && this.updatedAt == chat.updatedAt && this.pinned == chat.pinned;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + Boolean.hashCode(this.pinned);
        }

        public String toString() {
            return "Chat(id=" + this.id + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", pinned=" + this.pinned + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Chat(String str, String str2, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i & 8) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(str, str2, j, z2);
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public String getId() {
            return this.id;
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public String getTitle() {
            return this.title;
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public long getUpdatedAt() {
            return this.updatedAt;
        }

        public final boolean getPinned() {
            return this.pinned;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Chat(String id, String title, long updatedAt, boolean pinned) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
            this.title = title;
            this.updatedAt = updatedAt;
            this.pinned = pinned;
        }
    }

    /* JADX INFO: compiled from: RecentItems.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/ui/glass/RecentItem$Group;", "Lcom/openminis/app/ui/glass/RecentItem;", "id", "", ChatSearchUnits.TITLE, "updatedAt", "", "members", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "getMembers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Group extends RecentItem {
        public static final int $stable = 8;
        private final String id;
        private final List<String> members;
        private final String title;
        private final long updatedAt;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Group copy$default(Group group, String str, String str2, long j, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = group.id;
            }
            if ((i & 2) != 0) {
                str2 = group.title;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                j = group.updatedAt;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                list = group.members;
            }
            return group.copy(str, str3, j2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        public final List<String> component4() {
            return this.members;
        }

        public final Group copy(String id, String title, long updatedAt, List<String> members) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(members, "members");
            return new Group(id, title, updatedAt, members);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Group)) {
                return false;
            }
            Group group = (Group) other;
            return Intrinsics.areEqual(this.id, group.id) && Intrinsics.areEqual(this.title, group.title) && this.updatedAt == group.updatedAt && Intrinsics.areEqual(this.members, group.members);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.members.hashCode();
        }

        public String toString() {
            return "Group(id=" + this.id + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", members=" + this.members + ")";
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public String getId() {
            return this.id;
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public String getTitle() {
            return this.title;
        }

        @Override // com.openminis.app.ui.glass.RecentItem
        public long getUpdatedAt() {
            return this.updatedAt;
        }

        public final List<String> getMembers() {
            return this.members;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Group(String id, String title, long updatedAt, List<String> members) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(members, "members");
            this.id = id;
            this.title = title;
            this.updatedAt = updatedAt;
            this.members = members;
        }
    }
}
