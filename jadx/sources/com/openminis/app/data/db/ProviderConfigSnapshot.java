package com.openminis.app.data.db;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderConfigMapping.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003JY\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\""}, d2 = {"Lcom/openminis/app/data/db/ProviderConfigSnapshot;", "", "instances", "", "Lcom/openminis/app/data/db/ProviderInstanceEntity;", "entries", "Lcom/openminis/app/data/db/ProviderModelEntryEntity;", "groups", "Lcom/openminis/app/data/db/ProviderModelGroupEntity;", "loopIds", "Lcom/openminis/app/data/db/ProviderAgentLoopIdEntity;", "meta", "Lcom/openminis/app/data/db/ProviderConfigMetaEntity;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getInstances", "()Ljava/util/List;", "getEntries", "getGroups", "getLoopIds", "getMeta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderConfigSnapshot {
    public static final int $stable = 8;
    private final List<ProviderModelEntryEntity> entries;
    private final List<ProviderModelGroupEntity> groups;
    private final List<ProviderInstanceEntity> instances;
    private final List<ProviderAgentLoopIdEntity> loopIds;
    private final List<ProviderConfigMetaEntity> meta;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProviderConfigSnapshot copy$default(ProviderConfigSnapshot providerConfigSnapshot, List list, List list2, List list3, List list4, List list5, int i, Object obj) {
        if ((i & 1) != 0) {
            list = providerConfigSnapshot.instances;
        }
        if ((i & 2) != 0) {
            list2 = providerConfigSnapshot.entries;
        }
        List list6 = list2;
        if ((i & 4) != 0) {
            list3 = providerConfigSnapshot.groups;
        }
        List list7 = list3;
        if ((i & 8) != 0) {
            list4 = providerConfigSnapshot.loopIds;
        }
        List list8 = list4;
        if ((i & 16) != 0) {
            list5 = providerConfigSnapshot.meta;
        }
        return providerConfigSnapshot.copy(list, list6, list7, list8, list5);
    }

    public final List<ProviderInstanceEntity> component1() {
        return this.instances;
    }

    public final List<ProviderModelEntryEntity> component2() {
        return this.entries;
    }

    public final List<ProviderModelGroupEntity> component3() {
        return this.groups;
    }

    public final List<ProviderAgentLoopIdEntity> component4() {
        return this.loopIds;
    }

    public final List<ProviderConfigMetaEntity> component5() {
        return this.meta;
    }

    public final ProviderConfigSnapshot copy(List<ProviderInstanceEntity> instances, List<ProviderModelEntryEntity> entries, List<ProviderModelGroupEntity> groups, List<ProviderAgentLoopIdEntity> loopIds, List<ProviderConfigMetaEntity> meta) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(loopIds, "loopIds");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new ProviderConfigSnapshot(instances, entries, groups, loopIds, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderConfigSnapshot)) {
            return false;
        }
        ProviderConfigSnapshot providerConfigSnapshot = (ProviderConfigSnapshot) other;
        return Intrinsics.areEqual(this.instances, providerConfigSnapshot.instances) && Intrinsics.areEqual(this.entries, providerConfigSnapshot.entries) && Intrinsics.areEqual(this.groups, providerConfigSnapshot.groups) && Intrinsics.areEqual(this.loopIds, providerConfigSnapshot.loopIds) && Intrinsics.areEqual(this.meta, providerConfigSnapshot.meta);
    }

    public int hashCode() {
        return (((((((this.instances.hashCode() * 31) + this.entries.hashCode()) * 31) + this.groups.hashCode()) * 31) + this.loopIds.hashCode()) * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "ProviderConfigSnapshot(instances=" + this.instances + ", entries=" + this.entries + ", groups=" + this.groups + ", loopIds=" + this.loopIds + ", meta=" + this.meta + ")";
    }

    public ProviderConfigSnapshot(List<ProviderInstanceEntity> instances, List<ProviderModelEntryEntity> entries, List<ProviderModelGroupEntity> groups, List<ProviderAgentLoopIdEntity> loopIds, List<ProviderConfigMetaEntity> meta) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(loopIds, "loopIds");
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.instances = instances;
        this.entries = entries;
        this.groups = groups;
        this.loopIds = loopIds;
        this.meta = meta;
    }

    public final List<ProviderInstanceEntity> getInstances() {
        return this.instances;
    }

    public final List<ProviderModelEntryEntity> getEntries() {
        return this.entries;
    }

    public final List<ProviderModelGroupEntity> getGroups() {
        return this.groups;
    }

    public final List<ProviderAgentLoopIdEntity> getLoopIds() {
        return this.loopIds;
    }

    public final List<ProviderConfigMetaEntity> getMeta() {
        return this.meta;
    }
}
