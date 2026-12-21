package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/memory/ProfileChange;", "", "Applied", "Rejected", "Lcom/mibot/core/memory/ProfileChange$Applied;", "Lcom/mibot/core/memory/ProfileChange$Rejected;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProfileChange {

    /* JADX INFO: compiled from: ProfileStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/memory/ProfileChange$Applied;", "Lcom/mibot/core/memory/ProfileChange;", "entry", "Lcom/mibot/core/memory/ProfileEntry;", "<init>", "(Lcom/mibot/core/memory/ProfileEntry;)V", "getEntry", "()Lcom/mibot/core/memory/ProfileEntry;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Applied implements ProfileChange {
        private final ProfileEntry entry;

        public static /* synthetic */ Applied copy$default(Applied applied, ProfileEntry profileEntry, int i, Object obj) {
            if ((i & 1) != 0) {
                profileEntry = applied.entry;
            }
            return applied.copy(profileEntry);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProfileEntry getEntry() {
            return this.entry;
        }

        public final Applied copy(ProfileEntry entry) {
            return new Applied(entry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Applied) && Intrinsics.areEqual(this.entry, ((Applied) other).entry);
        }

        public int hashCode() {
            if (this.entry == null) {
                return 0;
            }
            return this.entry.hashCode();
        }

        public String toString() {
            return "Applied(entry=" + this.entry + ")";
        }

        public Applied(ProfileEntry entry) {
            this.entry = entry;
        }

        public final ProfileEntry getEntry() {
            return this.entry;
        }
    }

    /* JADX INFO: compiled from: ProfileStore.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/memory/ProfileChange$Rejected;", "Lcom/mibot/core/memory/ProfileChange;", "code", "", "existing", "", "Lcom/mibot/core/memory/ProfileEntry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getExisting", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected implements ProfileChange {
        private final String code;
        private final List<ProfileEntry> existing;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rejected.code;
            }
            if ((i & 2) != 0) {
                list = rejected.existing;
            }
            return rejected.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final List<ProfileEntry> component2() {
            return this.existing;
        }

        public final Rejected copy(String code, List<ProfileEntry> existing) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(existing, "existing");
            return new Rejected(code, existing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            Rejected rejected = (Rejected) other;
            return Intrinsics.areEqual(this.code, rejected.code) && Intrinsics.areEqual(this.existing, rejected.existing);
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.existing.hashCode();
        }

        public String toString() {
            return "Rejected(code=" + this.code + ", existing=" + this.existing + ")";
        }

        public Rejected(String code, List<ProfileEntry> existing) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(existing, "existing");
            this.code = code;
            this.existing = existing;
        }

        public final String getCode() {
            return this.code;
        }

        public final List<ProfileEntry> getExisting() {
            return this.existing;
        }
    }
}
