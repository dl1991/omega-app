package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionSkillsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0007\b\tJ\b\u0010\u0006\u001a\u00020\u0000H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/ui/chat/SessionSkillsPage;", "", "skillId", "", "getSkillId", "()Ljava/lang/String;", "back", "List", "Detail", "File", "Lcom/openminis/app/ui/chat/SessionSkillsPage$Detail;", "Lcom/openminis/app/ui/chat/SessionSkillsPage$File;", "Lcom/openminis/app/ui/chat/SessionSkillsPage$List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SessionSkillsPage {
    SessionSkillsPage back();

    String getSkillId();

    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/SessionSkillsPage$List;", "Lcom/openminis/app/ui/chat/SessionSkillsPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class List implements SessionSkillsPage {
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
            return 1282614647;
        }

        public String toString() {
            return "List";
        }

        private List() {
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public SessionSkillsPage back() {
            return DefaultImpls.back(this);
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public String getSkillId() {
            return DefaultImpls.getSkillId(this);
        }
    }

    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/SessionSkillsPage$Detail;", "Lcom/openminis/app/ui/chat/SessionSkillsPage;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Detail implements SessionSkillsPage {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Detail copy$default(Detail detail, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = detail.id;
            }
            return detail.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Detail copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Detail(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Detail) && Intrinsics.areEqual(this.id, ((Detail) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Detail(id=" + this.id + ")";
        }

        public Detail(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public SessionSkillsPage back() {
            return DefaultImpls.back(this);
        }

        public final String getId() {
            return this.id;
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public String getSkillId() {
            return DefaultImpls.getSkillId(this);
        }
    }

    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/chat/SessionSkillsPage$File;", "Lcom/openminis/app/ui/chat/SessionSkillsPage;", "id", "", "relativePath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getRelativePath", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class File implements SessionSkillsPage {
        public static final int $stable = 0;
        private final String id;
        private final String relativePath;

        public static /* synthetic */ File copy$default(File file, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = file.id;
            }
            if ((i & 2) != 0) {
                str2 = file.relativePath;
            }
            return file.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRelativePath() {
            return this.relativePath;
        }

        public final File copy(String id, String relativePath) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            return new File(id, relativePath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof File)) {
                return false;
            }
            File file = (File) other;
            return Intrinsics.areEqual(this.id, file.id) && Intrinsics.areEqual(this.relativePath, file.relativePath);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.relativePath.hashCode();
        }

        public String toString() {
            return "File(id=" + this.id + ", relativePath=" + this.relativePath + ")";
        }

        public File(String id, String relativePath) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(relativePath, "relativePath");
            this.id = id;
            this.relativePath = relativePath;
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public SessionSkillsPage back() {
            return DefaultImpls.back(this);
        }

        public final String getId() {
            return this.id;
        }

        public final String getRelativePath() {
            return this.relativePath;
        }

        @Override // com.openminis.app.ui.chat.SessionSkillsPage
        public String getSkillId() {
            return DefaultImpls.getSkillId(this);
        }
    }

    /* JADX INFO: compiled from: SessionSkillsSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getSkillId(SessionSkillsPage $this) {
            if (Intrinsics.areEqual($this, List.INSTANCE)) {
                return null;
            }
            if ($this instanceof Detail) {
                return ((Detail) $this).getId();
            }
            if ($this instanceof File) {
                return ((File) $this).getId();
            }
            throw new NoWhenBranchMatchedException();
        }

        public static SessionSkillsPage back(SessionSkillsPage $this) {
            if (Intrinsics.areEqual($this, List.INSTANCE) || ($this instanceof Detail)) {
                return List.INSTANCE;
            }
            if ($this instanceof File) {
                return new Detail(((File) $this).getId());
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
