package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderAvailability.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/chat/ProviderAvailability;", "", "<init>", "()V", "problem", "Lcom/openminis/app/ui/chat/ProviderAvailability$Problem;", "instanceExists", "", "instanceEnabled", "Problem", "Identity", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderAvailability {
    public static final int $stable = 0;
    public static final ProviderAvailability INSTANCE = new ProviderAvailability();

    private ProviderAvailability() {
    }

    /* JADX INFO: compiled from: ProviderAvailability.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/ProviderAvailability$Problem;", "", "<init>", "(Ljava/lang/String;I)V", "REMOVED", "DISABLED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Problem {
        REMOVED,
        DISABLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Problem> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ProviderAvailability.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/chat/ProviderAvailability$Identity;", "", "entryId", "", "instanceId", "instanceLabel", "modelName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntryId", "()Ljava/lang/String;", "getInstanceId", "getInstanceLabel", "getModelName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Identity {
        public static final int $stable = 0;
        private final String entryId;
        private final String instanceId;
        private final String instanceLabel;
        private final String modelName;

        public static /* synthetic */ Identity copy$default(Identity identity, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = identity.entryId;
            }
            if ((i & 2) != 0) {
                str2 = identity.instanceId;
            }
            if ((i & 4) != 0) {
                str3 = identity.instanceLabel;
            }
            if ((i & 8) != 0) {
                str4 = identity.modelName;
            }
            return identity.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstanceLabel() {
            return this.instanceLabel;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModelName() {
            return this.modelName;
        }

        public final Identity copy(String entryId, String instanceId, String instanceLabel, String modelName) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(instanceLabel, "instanceLabel");
            Intrinsics.checkNotNullParameter(modelName, "modelName");
            return new Identity(entryId, instanceId, instanceLabel, modelName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Identity)) {
                return false;
            }
            Identity identity = (Identity) other;
            return Intrinsics.areEqual(this.entryId, identity.entryId) && Intrinsics.areEqual(this.instanceId, identity.instanceId) && Intrinsics.areEqual(this.instanceLabel, identity.instanceLabel) && Intrinsics.areEqual(this.modelName, identity.modelName);
        }

        public int hashCode() {
            return (((((this.entryId.hashCode() * 31) + this.instanceId.hashCode()) * 31) + this.instanceLabel.hashCode()) * 31) + this.modelName.hashCode();
        }

        public String toString() {
            return "Identity(entryId=" + this.entryId + ", instanceId=" + this.instanceId + ", instanceLabel=" + this.instanceLabel + ", modelName=" + this.modelName + ")";
        }

        public Identity(String entryId, String instanceId, String instanceLabel, String modelName) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Intrinsics.checkNotNullParameter(instanceLabel, "instanceLabel");
            Intrinsics.checkNotNullParameter(modelName, "modelName");
            this.entryId = entryId;
            this.instanceId = instanceId;
            this.instanceLabel = instanceLabel;
            this.modelName = modelName;
        }

        public final String getEntryId() {
            return this.entryId;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }

        public final String getInstanceLabel() {
            return this.instanceLabel;
        }

        public final String getModelName() {
            return this.modelName;
        }
    }

    public final Problem problem(boolean instanceExists, boolean instanceEnabled) {
        if (!instanceExists) {
            return Problem.REMOVED;
        }
        if (instanceEnabled) {
            return null;
        }
        return Problem.DISABLED;
    }
}
