package com.mibot.core.access;

import com.mibot.core.observation.ObservationKt;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppAccess.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0004J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/mibot/core/access/AppAccessState;", "", "blocked", "", "", "shareAllowed", "classifications", "", "Lcom/mibot/core/access/AppClassification;", "available", "", "revision", "", "<init>", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;ZJ)V", "getBlocked", "()Ljava/util/Set;", "getShareAllowed", "getClassifications", "()Ljava/util/Map;", "getAvailable", "()Z", "getRevision", "()J", "denial", "Lcom/mibot/core/access/AppAccessDenied;", "packageName", "canShare", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppAccessState {
    private final boolean available;
    private final Set<String> blocked;
    private final Map<String, AppClassification> classifications;
    private final long revision;
    private final Set<String> shareAllowed;

    public AppAccessState() {
        this(null, null, null, false, 0L, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppAccessState copy$default(AppAccessState appAccessState, Set set, Set set2, Map map, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            set = appAccessState.blocked;
        }
        if ((i & 2) != 0) {
            set2 = appAccessState.shareAllowed;
        }
        Set set3 = set2;
        if ((i & 4) != 0) {
            map = appAccessState.classifications;
        }
        Map map2 = map;
        if ((i & 8) != 0) {
            z = appAccessState.available;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            j = appAccessState.revision;
        }
        return appAccessState.copy(set, set3, map2, z2, j);
    }

    public final Set<String> component1() {
        return this.blocked;
    }

    public final Set<String> component2() {
        return this.shareAllowed;
    }

    public final Map<String, AppClassification> component3() {
        return this.classifications;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final AppAccessState copy(Set<String> blocked, Set<String> shareAllowed, Map<String, AppClassification> classifications, boolean available, long revision) {
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        Intrinsics.checkNotNullParameter(shareAllowed, "shareAllowed");
        Intrinsics.checkNotNullParameter(classifications, "classifications");
        return new AppAccessState(blocked, shareAllowed, classifications, available, revision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppAccessState)) {
            return false;
        }
        AppAccessState appAccessState = (AppAccessState) other;
        return Intrinsics.areEqual(this.blocked, appAccessState.blocked) && Intrinsics.areEqual(this.shareAllowed, appAccessState.shareAllowed) && Intrinsics.areEqual(this.classifications, appAccessState.classifications) && this.available == appAccessState.available && this.revision == appAccessState.revision;
    }

    public int hashCode() {
        return (((((((this.blocked.hashCode() * 31) + this.shareAllowed.hashCode()) * 31) + this.classifications.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + Long.hashCode(this.revision);
    }

    public String toString() {
        return "AppAccessState(blocked=" + this.blocked + ", shareAllowed=" + this.shareAllowed + ", classifications=" + this.classifications + ", available=" + this.available + ", revision=" + this.revision + ")";
    }

    public AppAccessState(Set<String> blocked, Set<String> shareAllowed, Map<String, AppClassification> classifications, boolean available, long revision) {
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        Intrinsics.checkNotNullParameter(shareAllowed, "shareAllowed");
        Intrinsics.checkNotNullParameter(classifications, "classifications");
        this.blocked = blocked;
        this.shareAllowed = shareAllowed;
        this.classifications = classifications;
        this.available = available;
        this.revision = revision;
    }

    public /* synthetic */ AppAccessState(Set set, Set set2, Map map, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.emptySet() : set, (i & 2) != 0 ? SetsKt.emptySet() : set2, (i & 4) != 0 ? MapsKt.emptyMap() : map, (i & 8) != 0 ? true : z, (i & 16) != 0 ? 0L : j);
    }

    public final Set<String> getBlocked() {
        return this.blocked;
    }

    public final Set<String> getShareAllowed() {
        return this.shareAllowed;
    }

    public final Map<String, AppClassification> getClassifications() {
        return this.classifications;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final long getRevision() {
        return this.revision;
    }

    public final AppAccessDenied denial(String packageName) {
        if (!this.available) {
            return new AppAccessDenied("app_access_unavailable", null);
        }
        String str = packageName;
        if ((str == null || StringsKt.isBlank(str)) && !this.blocked.isEmpty()) {
            return new AppAccessDenied("app_access_unverified", null);
        }
        if (CollectionsKt.contains(this.blocked, packageName)) {
            return new AppAccessDenied("app_blocked", packageName);
        }
        return null;
    }

    public final boolean canShare(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.available && (!this.blocked.contains(packageName) || this.shareAllowed.contains(packageName));
    }
}
