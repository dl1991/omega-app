package com.openminis.app.ui.sessions;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupPickerSheet.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/sessions/GroupChoice;", "", "Existing", "Create", "RemoveFromGroup", "Lcom/openminis/app/ui/sessions/GroupChoice$Create;", "Lcom/openminis/app/ui/sessions/GroupChoice$Existing;", "Lcom/openminis/app/ui/sessions/GroupChoice$RemoveFromGroup;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GroupChoice {

    /* JADX INFO: compiled from: GroupPickerSheet.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/sessions/GroupChoice$Existing;", "Lcom/openminis/app/ui/sessions/GroupChoice;", "folderId", "", "<init>", "(Ljava/lang/String;)V", "getFolderId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Existing implements GroupChoice {
        public static final int $stable = 0;
        private final String folderId;

        public static /* synthetic */ Existing copy$default(Existing existing, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = existing.folderId;
            }
            return existing.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFolderId() {
            return this.folderId;
        }

        public final Existing copy(String folderId) {
            Intrinsics.checkNotNullParameter(folderId, "folderId");
            return new Existing(folderId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Existing) && Intrinsics.areEqual(this.folderId, ((Existing) other).folderId);
        }

        public int hashCode() {
            return this.folderId.hashCode();
        }

        public String toString() {
            return "Existing(folderId=" + this.folderId + ")";
        }

        public Existing(String folderId) {
            Intrinsics.checkNotNullParameter(folderId, "folderId");
            this.folderId = folderId;
        }

        public final String getFolderId() {
            return this.folderId;
        }
    }

    /* JADX INFO: compiled from: GroupPickerSheet.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/sessions/GroupChoice$Create;", "Lcom/openminis/app/ui/sessions/GroupChoice;", HintConstants.AUTOFILL_HINT_NAME, "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Create implements GroupChoice {
        public static final int $stable = 0;
        private final String description;
        private final String name;

        public static /* synthetic */ Create copy$default(Create create, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = create.name;
            }
            if ((i & 2) != 0) {
                str2 = create.description;
            }
            return create.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final Create copy(String name, String description) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Create(name, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Create)) {
                return false;
            }
            Create create = (Create) other;
            return Intrinsics.areEqual(this.name, create.name) && Intrinsics.areEqual(this.description, create.description);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + (this.description == null ? 0 : this.description.hashCode());
        }

        public String toString() {
            return "Create(name=" + this.name + ", description=" + this.description + ")";
        }

        public Create(String name, String description) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.description = description;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: GroupPickerSheet.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/sessions/GroupChoice$RemoveFromGroup;", "Lcom/openminis/app/ui/sessions/GroupChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RemoveFromGroup implements GroupChoice {
        public static final int $stable = 0;
        public static final RemoveFromGroup INSTANCE = new RemoveFromGroup();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RemoveFromGroup)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2040071050;
        }

        public String toString() {
            return "RemoveFromGroup";
        }

        private RemoveFromGroup() {
        }
    }
}
