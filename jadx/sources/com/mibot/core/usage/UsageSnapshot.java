package com.mibot.core.usage;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageLedger.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/usage/UsageSnapshot;", "", "rows", "", "Lcom/mibot/core/usage/UsageRow;", "providerNames", "", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getRows", "()Ljava/util/List;", "getProviderNames", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UsageSnapshot {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final UsageSnapshot EMPTY = new UsageSnapshot(CollectionsKt.emptyList(), MapsKt.emptyMap());
    private final Map<String, String> providerNames;
    private final List<UsageRow> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UsageSnapshot copy$default(UsageSnapshot usageSnapshot, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = usageSnapshot.rows;
        }
        if ((i & 2) != 0) {
            map = usageSnapshot.providerNames;
        }
        return usageSnapshot.copy(list, map);
    }

    public final List<UsageRow> component1() {
        return this.rows;
    }

    public final Map<String, String> component2() {
        return this.providerNames;
    }

    public final UsageSnapshot copy(List<UsageRow> rows, Map<String, String> providerNames) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(providerNames, "providerNames");
        return new UsageSnapshot(rows, providerNames);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsageSnapshot)) {
            return false;
        }
        UsageSnapshot usageSnapshot = (UsageSnapshot) other;
        return Intrinsics.areEqual(this.rows, usageSnapshot.rows) && Intrinsics.areEqual(this.providerNames, usageSnapshot.providerNames);
    }

    public int hashCode() {
        return (this.rows.hashCode() * 31) + this.providerNames.hashCode();
    }

    public String toString() {
        return "UsageSnapshot(rows=" + this.rows + ", providerNames=" + this.providerNames + ")";
    }

    /* JADX INFO: compiled from: UsageLedger.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/usage/UsageSnapshot$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/mibot/core/usage/UsageSnapshot;", "getEMPTY", "()Lcom/mibot/core/usage/UsageSnapshot;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UsageSnapshot getEMPTY() {
            return UsageSnapshot.EMPTY;
        }
    }

    public UsageSnapshot(List<UsageRow> rows, Map<String, String> providerNames) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(providerNames, "providerNames");
        this.rows = rows;
        this.providerNames = providerNames;
    }

    public final Map<String, String> getProviderNames() {
        return this.providerNames;
    }

    public final List<UsageRow> getRows() {
        return this.rows;
    }
}
