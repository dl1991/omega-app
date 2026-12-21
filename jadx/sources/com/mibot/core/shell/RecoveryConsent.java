package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\fJ\u0016\u0010\u0015\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/mibot/core/shell/RecoveryConsent;", "", "applied", "", "Lcom/mibot/core/shell/RecoveryCapability;", "declined", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getApplied", "()Ljava/util/Set;", "getDeclined", "wants", "", "c", "isApplied", "pending", "", "getPending", "()Ljava/util/List;", "chose", "on", "withApplied", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecoveryConsent {
    private final Set<RecoveryCapability> applied;
    private final Set<RecoveryCapability> declined;

    /* JADX WARN: Multi-variable type inference failed */
    public RecoveryConsent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecoveryConsent copy$default(RecoveryConsent recoveryConsent, Set set, Set set2, int i, Object obj) {
        if ((i & 1) != 0) {
            set = recoveryConsent.applied;
        }
        if ((i & 2) != 0) {
            set2 = recoveryConsent.declined;
        }
        return recoveryConsent.copy(set, set2);
    }

    public final Set<RecoveryCapability> component1() {
        return this.applied;
    }

    public final Set<RecoveryCapability> component2() {
        return this.declined;
    }

    public final RecoveryConsent copy(Set<? extends RecoveryCapability> applied, Set<? extends RecoveryCapability> declined) {
        Intrinsics.checkNotNullParameter(applied, "applied");
        Intrinsics.checkNotNullParameter(declined, "declined");
        return new RecoveryConsent(applied, declined);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecoveryConsent)) {
            return false;
        }
        RecoveryConsent recoveryConsent = (RecoveryConsent) other;
        return Intrinsics.areEqual(this.applied, recoveryConsent.applied) && Intrinsics.areEqual(this.declined, recoveryConsent.declined);
    }

    public int hashCode() {
        return (this.applied.hashCode() * 31) + this.declined.hashCode();
    }

    public String toString() {
        return "RecoveryConsent(applied=" + this.applied + ", declined=" + this.declined + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecoveryConsent(Set<? extends RecoveryCapability> applied, Set<? extends RecoveryCapability> declined) {
        Intrinsics.checkNotNullParameter(applied, "applied");
        Intrinsics.checkNotNullParameter(declined, "declined");
        this.applied = applied;
        this.declined = declined;
    }

    public /* synthetic */ RecoveryConsent(Set set, Set set2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2);
    }

    public final Set<RecoveryCapability> getApplied() {
        return this.applied;
    }

    public final Set<RecoveryCapability> getDeclined() {
        return this.declined;
    }

    public final boolean wants(RecoveryCapability c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return !this.declined.contains(c);
    }

    public final boolean isApplied(RecoveryCapability c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return this.applied.contains(c);
    }

    public final List<RecoveryCapability> getPending() {
        Iterable $this$filter$iv = RecoveryCapability.getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (RecoveryCapability recoveryCapability : $this$filter$iv) {
            RecoveryCapability it = recoveryCapability;
            if (wants(it) && !isApplied(it)) {
                destination$iv$iv.add(recoveryCapability);
            }
        }
        return (List) destination$iv$iv;
    }

    public final RecoveryConsent chose(RecoveryCapability c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        Set<RecoveryCapability> set = this.declined;
        return copy$default(this, null, on ? SetsKt.minus(set, c) : SetsKt.plus(set, c), 1, null);
    }

    public final RecoveryConsent withApplied(RecoveryCapability c, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        Set<RecoveryCapability> set = this.applied;
        return copy$default(this, on ? SetsKt.plus(set, c) : SetsKt.minus(set, c), null, 2, null);
    }
}
