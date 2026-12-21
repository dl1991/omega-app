package com.openminis.app.backup;

import com.omegabot.core.OmegaControl;
import com.openminis.app.data.model.FallbackStrategy;
import com.openminis.app.data.model.ImageEndpointMode;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ModelOverrides;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderCredential;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.RoutingStrategy;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.model.SubAgentRoster;
import com.openminis.app.data.model.ThinkingLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: BackupProviderMerge.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002#$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J.\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0017H\u0002J&\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001cJ&\u0010\u001d\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001cJ.\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u001c¨\u0006%"}, d2 = {"Lcom/openminis/app/backup/BackupProviderMerge;", "", "<init>", "()V", "counts", "Lcom/openminis/app/backup/BackupProviderMerge$RestoreCounts;", "result", "Lcom/openminis/app/backup/BackupProviderMerge$Result;", "packageInstanceIds", "", "", "credentialsWritten", "key", "e", "Lcom/openminis/app/data/model/ModelEntry;", "merge", "local", "Lcom/openminis/app/data/model/ProviderConfig;", "remote", "log", "Lkotlin/Function1;", "", "backupWins", "Lcom/openminis/app/data/model/ModelGroup;", "backup", "rewriteBindingJson", "binding", "rewrites", "", "rewriteLegacyModelId", "modelId", "rewriteSubAgents", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "agents", "Result", "RestoreCounts", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class BackupProviderMerge {
    public static final int $stable = 0;
    public static final BackupProviderMerge INSTANCE = new BackupProviderMerge();

    private BackupProviderMerge() {
    }

    /* JADX INFO: compiled from: BackupProviderMerge.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003Jq\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016¨\u0006+"}, d2 = {"Lcom/openminis/app/backup/BackupProviderMerge$Result;", "", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "groupIdRewrites", "", "", "entriesAdded", "", "entriesUpdated", "instancesAdded", "", "instancesChanged", "groupsAdded", "groupsChanged", "<init>", "(Lcom/openminis/app/data/model/ProviderConfig;Ljava/util/Map;IILjava/util/Set;Ljava/util/Set;II)V", "getConfig", "()Lcom/openminis/app/data/model/ProviderConfig;", "getGroupIdRewrites", "()Ljava/util/Map;", "getEntriesAdded", "()I", "getEntriesUpdated", "getInstancesAdded", "()Ljava/util/Set;", "getInstancesChanged", "getGroupsAdded", "getGroupsChanged", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final ProviderConfig config;
        private final int entriesAdded;
        private final int entriesUpdated;
        private final Map<String, String> groupIdRewrites;
        private final int groupsAdded;
        private final int groupsChanged;
        private final Set<String> instancesAdded;
        private final Set<String> instancesChanged;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ProviderConfig getConfig() {
            return this.config;
        }

        public final Map<String, String> component2() {
            return this.groupIdRewrites;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getEntriesAdded() {
            return this.entriesAdded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getEntriesUpdated() {
            return this.entriesUpdated;
        }

        public final Set<String> component5() {
            return this.instancesAdded;
        }

        public final Set<String> component6() {
            return this.instancesChanged;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getGroupsAdded() {
            return this.groupsAdded;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getGroupsChanged() {
            return this.groupsChanged;
        }

        public final Result copy(ProviderConfig config, Map<String, String> groupIdRewrites, int entriesAdded, int entriesUpdated, Set<String> instancesAdded, Set<String> instancesChanged, int groupsAdded, int groupsChanged) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(groupIdRewrites, "groupIdRewrites");
            Intrinsics.checkNotNullParameter(instancesAdded, "instancesAdded");
            Intrinsics.checkNotNullParameter(instancesChanged, "instancesChanged");
            return new Result(config, groupIdRewrites, entriesAdded, entriesUpdated, instancesAdded, instancesChanged, groupsAdded, groupsChanged);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.config, result.config) && Intrinsics.areEqual(this.groupIdRewrites, result.groupIdRewrites) && this.entriesAdded == result.entriesAdded && this.entriesUpdated == result.entriesUpdated && Intrinsics.areEqual(this.instancesAdded, result.instancesAdded) && Intrinsics.areEqual(this.instancesChanged, result.instancesChanged) && this.groupsAdded == result.groupsAdded && this.groupsChanged == result.groupsChanged;
        }

        public int hashCode() {
            return (((((((((((((this.config.hashCode() * 31) + this.groupIdRewrites.hashCode()) * 31) + Integer.hashCode(this.entriesAdded)) * 31) + Integer.hashCode(this.entriesUpdated)) * 31) + this.instancesAdded.hashCode()) * 31) + this.instancesChanged.hashCode()) * 31) + Integer.hashCode(this.groupsAdded)) * 31) + Integer.hashCode(this.groupsChanged);
        }

        public String toString() {
            return "Result(config=" + this.config + ", groupIdRewrites=" + this.groupIdRewrites + ", entriesAdded=" + this.entriesAdded + ", entriesUpdated=" + this.entriesUpdated + ", instancesAdded=" + this.instancesAdded + ", instancesChanged=" + this.instancesChanged + ", groupsAdded=" + this.groupsAdded + ", groupsChanged=" + this.groupsChanged + ")";
        }

        public Result(ProviderConfig config, Map<String, String> map, int entriesAdded, int entriesUpdated, Set<String> set, Set<String> set2, int groupsAdded, int groupsChanged) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(map, "groupIdRewrites");
            Intrinsics.checkNotNullParameter(set, "instancesAdded");
            Intrinsics.checkNotNullParameter(set2, "instancesChanged");
            this.config = config;
            this.groupIdRewrites = map;
            this.entriesAdded = entriesAdded;
            this.entriesUpdated = entriesUpdated;
            this.instancesAdded = set;
            this.instancesChanged = set2;
            this.groupsAdded = groupsAdded;
            this.groupsChanged = groupsChanged;
        }

        public /* synthetic */ Result(ProviderConfig providerConfig, Map map, int i, int i2, Set set, Set set2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(providerConfig, map, (i5 & 4) != 0 ? 0 : i, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? SetsKt.emptySet() : set, (i5 & 32) != 0 ? SetsKt.emptySet() : set2, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? 0 : i4);
        }

        public final ProviderConfig getConfig() {
            return this.config;
        }

        public final Map<String, String> getGroupIdRewrites() {
            return this.groupIdRewrites;
        }

        public final int getEntriesAdded() {
            return this.entriesAdded;
        }

        public final int getEntriesUpdated() {
            return this.entriesUpdated;
        }

        public final Set<String> getInstancesAdded() {
            return this.instancesAdded;
        }

        public final Set<String> getInstancesChanged() {
            return this.instancesChanged;
        }

        public final int getGroupsAdded() {
            return this.groupsAdded;
        }

        public final int getGroupsChanged() {
            return this.groupsChanged;
        }
    }

    /* JADX INFO: compiled from: BackupProviderMerge.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/backup/BackupProviderMerge$RestoreCounts;", "", "imported", "", "updated", "skipped", "<init>", "(III)V", "getImported", "()I", "getUpdated", "getSkipped", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    public static final /* data */ class RestoreCounts {
        public static final int $stable = 0;
        private final int imported;
        private final int skipped;
        private final int updated;

        public static /* synthetic */ RestoreCounts copy$default(RestoreCounts restoreCounts, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = restoreCounts.imported;
            }
            if ((i4 & 2) != 0) {
                i2 = restoreCounts.updated;
            }
            if ((i4 & 4) != 0) {
                i3 = restoreCounts.skipped;
            }
            return restoreCounts.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getImported() {
            return this.imported;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUpdated() {
            return this.updated;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSkipped() {
            return this.skipped;
        }

        public final RestoreCounts copy(int imported, int updated, int skipped) {
            return new RestoreCounts(imported, updated, skipped);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RestoreCounts)) {
                return false;
            }
            RestoreCounts restoreCounts = (RestoreCounts) other;
            return this.imported == restoreCounts.imported && this.updated == restoreCounts.updated && this.skipped == restoreCounts.skipped;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.imported) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.skipped);
        }

        public String toString() {
            return "RestoreCounts(imported=" + this.imported + ", updated=" + this.updated + ", skipped=" + this.skipped + ")";
        }

        public RestoreCounts(int imported, int updated, int skipped) {
            this.imported = imported;
            this.updated = updated;
            this.skipped = skipped;
        }

        public final int getImported() {
            return this.imported;
        }

        public final int getSkipped() {
            return this.skipped;
        }

        public final int getUpdated() {
            return this.updated;
        }
    }

    public final RestoreCounts counts(Result result, Collection<String> packageInstanceIds, Collection<String> credentialsWritten) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(packageInstanceIds, "packageInstanceIds");
        Intrinsics.checkNotNullParameter(credentialsWritten, "credentialsWritten");
        Set pkg = CollectionsKt.toSet(packageInstanceIds);
        Set added = CollectionsKt.intersect(result.getInstancesAdded(), pkg);
        Set changed = SetsKt.minus(CollectionsKt.intersect(SetsKt.plus(result.getInstancesChanged(), credentialsWritten), pkg), added);
        return new RestoreCounts(added.size() + result.getGroupsAdded(), changed.size() + result.getGroupsChanged(), (pkg.size() - added.size()) - changed.size());
    }

    private final String key(ModelEntry e) {
        return e.getProviderInstanceId() + "/" + e.getBaseModel().getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Result merge$default(BackupProviderMerge backupProviderMerge, ProviderConfig providerConfig, ProviderConfig providerConfig2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return backupProviderMerge.merge(providerConfig, providerConfig2, function1);
    }

    /* JADX WARN: Code duplicated, block: B:195:0x08a9 A[LOOP:21: B:183:0x0861->B:195:0x08a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x08a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x037e  */
    /* JADX WARN: Code duplicated, block: B:76:0x038c  */
    public final Result merge(ProviderConfig local, ProviderConfig remote, Function1<? super String, Unit> log) {
        Iterator<SubAgentDefinition> it;
        boolean clash;
        Iterable $this$any$iv;
        boolean z;
        String id;
        Object element$iv;
        ModelEntry next;
        HashMap indexByKey;
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Iterable<ModelEntry> $this$associate$iv = local.getModelEntries();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (ModelEntry it2 : $this$associate$iv) {
            Pair pair = TuplesKt.to(it2.getUuid(), INSTANCE.key(it2));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        Map localIds = destination$iv$iv;
        Iterable<ModelEntry> $this$associate$iv2 = remote.getModelEntries();
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (ModelEntry it3 : $this$associate$iv2) {
            Iterable $this$associate$iv3 = $this$associate$iv2;
            Pair pair2 = TuplesKt.to(it3.getUuid(), INSTANCE.key(it3));
            destination$iv$iv2.put(pair2.getFirst(), pair2.getSecond());
            $this$associate$iv2 = $this$associate$iv3;
        }
        Iterable $this$associateBy$iv = local.getInstances();
        int capacity$iv3 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv3 = new LinkedHashMap(capacity$iv3);
        for (Object element$iv$iv : $this$associateBy$iv) {
            destination$iv$iv3.put(((ProviderInstance) element$iv$iv).getId(), element$iv$iv);
        }
        List instances = new ArrayList();
        Set placedInstances = new LinkedHashSet();
        Set instancesAdded = new LinkedHashSet();
        Set instancesChanged = new LinkedHashSet();
        for (ProviderInstance ri : remote.getInstances()) {
            if (placedInstances.add(ri.getId())) {
                ProviderInstance li = (ProviderInstance) destination$iv$iv3.get(ri.getId());
                if (li == null) {
                    instances.add(ri);
                    instancesAdded.add(ri.getId());
                } else {
                    ProviderInstance next2 = ProviderInstance.copy$default(ri, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, 0L, (String) null, false, (String) null, false, (ImageEndpointMode) null, li.getImageEndpointMode() == ri.getImageEndpointMode() ? li.getImageEndpointResolved() : null, false, 6143, (Object) null);
                    if (!Intrinsics.areEqual(ProviderInstance.copy$default(next2, (String) null, (String) null, (ProviderType) null, (ProviderCredential) null, false, li.getCreatedAt(), (String) null, false, (String) null, false, (ImageEndpointMode) null, (ImageEndpointMode) null, false, 8159, (Object) null), li)) {
                        instancesChanged.add(li.getId());
                    }
                    instances.add(next2);
                }
            }
        }
        for (ProviderInstance li2 : local.getInstances()) {
            if (placedInstances.add(li2.getId())) {
                instances.add(li2);
            }
        }
        List entries = CollectionsKt.toMutableList(local.getModelEntries());
        HashMap indexByKey2 = new HashMap();
        List $this$forEachIndexed$iv = entries;
        int $i$f$forEachIndexed = 0;
        int i = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ModelEntry e = (ModelEntry) item$iv;
            indexByKey2.putIfAbsent(INSTANCE.key(e), Integer.valueOf(i));
            i = index$iv;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
            $i$f$forEachIndexed = $i$f$forEachIndexed;
        }
        Iterator it4 = remote.getModelEntries().iterator();
        int added = 0;
        int updated = 0;
        while (it4.hasNext()) {
            ModelEntry re = (ModelEntry) it4.next();
            String k = key(re);
            Integer i2 = (Integer) indexByKey2.get(k);
            if (i2 == null) {
                indexByKey2.put(k, Integer.valueOf(entries.size()));
                entries.add(ModelEntry.copy$default(re, (String) null, (LLMModel) null, (ModelOverrides) null, false, false, k, (Long) null, (Long) null, 223, (Object) null));
                added++;
                if (destination$iv$iv3.containsKey(re.getProviderInstanceId())) {
                    instancesChanged.add(re.getProviderInstanceId());
                }
            } else {
                ModelEntry le = (ModelEntry) entries.get(i2.intValue());
                if (Intrinsics.areEqual(le.getOverrides(), re.getOverrides()) && le.isHidden() == re.isHidden()) {
                    next = le;
                } else {
                    ModelOverrides overrides = re.getOverrides();
                    boolean zIsHidden = re.isHidden();
                    Long userModifiedAt = re.getUserModifiedAt();
                    if (userModifiedAt == null) {
                        userModifiedAt = le.getUserModifiedAt();
                    }
                    next = ModelEntry.copy$default(le, (String) null, (LLMModel) null, overrides, false, zIsHidden, (String) null, userModifiedAt, (Long) null, 171, (Object) null);
                    updated++;
                }
                String ln = le.getBaseModel().getDisplayName();
                Iterator it5 = it4;
                String rn = re.getBaseModel().getDisplayName();
                if (StringsKt.isBlank(ln)) {
                    indexByKey = indexByKey2;
                } else {
                    indexByKey = indexByKey2;
                    if (Intrinsics.areEqual(ln, le.getBaseModel().getId())) {
                    }
                    if (!Intrinsics.areEqual(next, le)) {
                        instancesChanged.add(le.getProviderInstanceId());
                    }
                    entries.set(i2.intValue(), next);
                    it4 = it5;
                    indexByKey2 = indexByKey;
                }
                if (!StringsKt.isBlank(rn) && !Intrinsics.areEqual(rn, re.getBaseModel().getId())) {
                    next = ModelEntry.copy$default(next, (String) null, LLMModel.copy$default(next.getBaseModel(), (String) null, rn, (String) null, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, (String) null, (List) null, (Boolean) null, (List) null, (List) null, (String) null, (List) null, 16381, (Object) null), (ModelOverrides) null, false, false, (String) null, (Long) null, (Long) null, 253, (Object) null);
                }
                if (!Intrinsics.areEqual(next, le)) {
                    instancesChanged.add(le.getProviderInstanceId());
                }
                entries.set(i2.intValue(), next);
                it4 = it5;
                indexByKey2 = indexByKey;
            }
        }
        Iterable $this$map$iv = local.getModelGroups();
        int $i$f$map = 0;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterable $this$mapTo$iv$iv = $this$map$iv;
        int $i$f$mapTo = 0;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ModelGroup it6 = (ModelGroup) item$iv$iv;
            Iterable $this$map$iv2 = $this$map$iv;
            Iterable $this$map$iv3 = it6.getMemberEntryIds();
            int $i$f$map2 = $i$f$map;
            Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
            int $i$f$mapTo2 = $i$f$mapTo;
            int $i$f$mapTo3 = CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10);
            Collection destination$iv$iv5 = new ArrayList($i$f$mapTo3);
            for (Object item$iv$iv2 : $this$map$iv3) {
                Iterable $this$map$iv4 = $this$map$iv3;
                String p0 = (String) item$iv$iv2;
                destination$iv$iv5.add(merge$localKey(localIds, p0));
                $this$map$iv3 = $this$map$iv4;
            }
            destination$iv$iv4.add(ModelGroup.copy$default(it6, (String) null, (String) null, CollectionsKt.toMutableList((List) destination$iv$iv5), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 251, (Object) null));
            $this$map$iv = $this$map$iv2;
            $i$f$map = $i$f$map2;
            $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            $i$f$mapTo = $i$f$mapTo2;
        }
        List<ModelGroup> localGroups = (List) destination$iv$iv4;
        Iterable $this$map$iv5 = remote.getModelGroups();
        int $i$f$map3 = 0;
        Collection destination$iv$iv6 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
        Iterable $this$mapTo$iv$iv3 = $this$map$iv5;
        int $i$f$mapTo4 = 0;
        for (Object item$iv$iv3 : $this$mapTo$iv$iv3) {
            ModelGroup it7 = (ModelGroup) item$iv$iv3;
            Iterable $this$map$iv6 = $this$map$iv5;
            Iterable $this$map$iv7 = it7.getMemberEntryIds();
            int $i$f$map4 = $i$f$map3;
            Iterable $this$mapTo$iv$iv4 = $this$mapTo$iv$iv3;
            int $i$f$mapTo5 = $i$f$mapTo4;
            int $i$f$mapTo6 = CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10);
            Collection destination$iv$iv7 = new ArrayList($i$f$mapTo6);
            for (Object item$iv$iv4 : $this$map$iv7) {
                Iterable $this$map$iv8 = $this$map$iv7;
                String p1 = (String) item$iv$iv4;
                destination$iv$iv7.add(merge$remoteKey(destination$iv$iv2, p1));
                $this$map$iv7 = $this$map$iv8;
            }
            destination$iv$iv6.add(ModelGroup.copy$default(it7, (String) null, (String) null, CollectionsKt.toMutableList((List) destination$iv$iv7), (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 251, (Object) null));
            $this$map$iv5 = $this$map$iv6;
            $i$f$map3 = $i$f$map4;
            $this$mapTo$iv$iv3 = $this$mapTo$iv$iv4;
            $i$f$mapTo4 = $i$f$mapTo5;
        }
        List remoteGroups = (List) destination$iv$iv6;
        List $this$associateBy$iv2 = localGroups;
        int $i$f$associateBy = 0;
        int capacity$iv4 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv2, 10)), 16);
        Map destination$iv$iv8 = new LinkedHashMap(capacity$iv4);
        for (Object element$iv$iv2 : $this$associateBy$iv2) {
            Iterable $this$associateBy$iv3 = $this$associateBy$iv2;
            destination$iv$iv8.put(((ModelGroup) element$iv$iv2).getId(), element$iv$iv2);
            $this$associateBy$iv2 = $this$associateBy$iv3;
            $i$f$associateBy = $i$f$associateBy;
        }
        Map localById = destination$iv$iv8;
        List $this$map$iv9 = remoteGroups;
        Collection destination$iv$iv9 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv9, 10));
        for (Object item$iv$iv5 : $this$map$iv9) {
            destination$iv$iv9.add(((ModelGroup) item$iv$iv5).getId());
            $this$map$iv9 = $this$map$iv9;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv9;
        int $i$f$filter = 0;
        Collection destination$iv$iv10 = new ArrayList();
        for (Object element$iv$iv3 : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            int $i$f$filter2 = $i$f$filter;
            if (localById.containsKey((String) element$iv$iv3)) {
                destination$iv$iv10.add(element$iv$iv3);
            }
            $this$filter$iv = $this$filter$iv2;
            $i$f$filter = $i$f$filter2;
        }
        Set claimed = CollectionsKt.toMutableSet((List) destination$iv$iv10);
        LinkedHashMap rewrites = new LinkedHashMap();
        List groups = new ArrayList();
        Set placedGroups = new LinkedHashSet();
        Iterator it8 = remoteGroups.iterator();
        int groupsAdded = 0;
        int groupsChanged = 0;
        while (it8.hasNext()) {
            ModelGroup rg = (ModelGroup) it8.next();
            ModelGroup target = (ModelGroup) localById.get(rg.getId());
            if (target == null) {
                List $this$firstOrNull$iv = localGroups;
                Iterator it9 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        it8 = it8;
                        element$iv = null;
                        break;
                    }
                    element$iv = it9.next();
                    ModelGroup it10 = (ModelGroup) element$iv;
                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    it8 = it8;
                    if (Intrinsics.areEqual(it10.getName(), rg.getName()) && !claimed.contains(it10.getId())) {
                        break;
                    }
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    it8 = it8;
                }
                ModelGroup it11 = (ModelGroup) element$iv;
                if (it11 != null) {
                    claimed.add(it11.getId());
                    rewrites.put(rg.getId(), it11.getId());
                    if (log != null) {
                        log.invoke("[Restore] group '" + rg.getName() + "' " + rg.getId() + " merged into local " + it11.getId() + " (same name)");
                        Unit unit = Unit.INSTANCE;
                    }
                    target = it11;
                } else {
                    placedInstances = placedInstances;
                    target = null;
                }
            } else {
                it8 = it8;
                placedInstances = placedInstances;
            }
            if (target == null || (id = target.getId()) == null) {
                id = rg.getId();
            }
            if (placedGroups.add(id)) {
                if (target == null) {
                    groups.add(rg);
                    groupsAdded++;
                } else {
                    ModelGroup next3 = backupWins(rg, target);
                    if (!Intrinsics.areEqual(next3, target) || !Intrinsics.areEqual(rg.getId(), target.getId())) {
                        groupsChanged++;
                    }
                    groups.add(next3);
                }
            }
        }
        for (ModelGroup lg : localGroups) {
            if (placedGroups.add(lg.getId())) {
                groups.add(lg);
            }
        }
        Iterable $this$map$iv10 = local.getAgentLoopModelEntryIds();
        Collection destination$iv$iv11 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv10, 10));
        for (Object item$iv$iv6 : $this$map$iv10) {
            Iterable $this$map$iv11 = $this$map$iv10;
            String p2 = (String) item$iv$iv6;
            destination$iv$iv11.add(merge$localKey(localIds, p2));
            $this$map$iv10 = $this$map$iv11;
        }
        ArrayList arrayList = (List) destination$iv$iv11;
        Iterable $this$map$iv12 = remote.getAgentLoopModelEntryIds();
        Collection destination$iv$iv12 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv12, 10));
        for (Object item$iv$iv7 : $this$map$iv12) {
            Map localIds2 = localIds;
            String p3 = (String) item$iv$iv7;
            destination$iv$iv12.add(merge$remoteKey(destination$iv$iv2, p3));
            localIds = localIds2;
        }
        List agentEntries = CollectionsKt.distinct(CollectionsKt.plus(arrayList, (List) destination$iv$iv12));
        Iterable $this$map$iv13 = CollectionsKt.plus(local.getAgentLoopGroupIds(), remote.getAgentLoopGroupIds());
        Collection destination$iv$iv13 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv13, 10));
        for (Object item$iv$iv8 : $this$map$iv13) {
            Iterable $this$map$iv14 = $this$map$iv13;
            String it12 = (String) item$iv$iv8;
            String str = (String) rewrites.get(it12);
            if (str != null) {
                it12 = str;
            }
            destination$iv$iv13.add(it12);
            $this$map$iv13 = $this$map$iv14;
        }
        List agentGroups = CollectionsKt.distinct((List) destination$iv$iv13);
        List subAgents = CollectionsKt.toMutableList(rewriteSubAgents(local.getSubAgents(), rewrites));
        Iterator<SubAgentDefinition> it13 = rewriteSubAgents(remote.getSubAgents(), rewrites).iterator();
        while (it13.hasNext()) {
            SubAgentDefinition r = it13.next();
            List $this$any$iv2 = subAgents;
            if (($this$any$iv2 instanceof Collection) && $this$any$iv2.isEmpty()) {
                it = it13;
                clash = false;
            } else {
                Iterator it14 = $this$any$iv2.iterator();
                while (true) {
                    if (!it14.hasNext()) {
                        it = it13;
                        clash = false;
                        break;
                    }
                    Object element$iv2 = it14.next();
                    SubAgentDefinition it15 = (SubAgentDefinition) element$iv2;
                    it = it13;
                    if (Intrinsics.areEqual(it15.getId(), r.getId())) {
                        $this$any$iv = $this$any$iv2;
                    } else {
                        $this$any$iv = $this$any$iv2;
                        if (!Intrinsics.areEqual(SubAgentRoster.INSTANCE.nameKey(it15.getName()), SubAgentRoster.INSTANCE.nameKey(r.getName()))) {
                            z = false;
                        }
                        if (z) {
                            clash = true;
                            break;
                        }
                        it13 = it;
                        $this$any$iv2 = $this$any$iv;
                    }
                    z = true;
                    if (z) {
                        clash = true;
                        break;
                    }
                    it13 = it;
                    $this$any$iv2 = $this$any$iv;
                }
            }
            if (!clash) {
                subAgents.add(r);
            }
            it13 = it;
        }
        ProviderConfig merged = ProviderConfig.copy$default(local, instances, entries, groups, merge$rw(rewrites, local.getDefaultPrimaryGroupId()), merge$rw(rewrites, local.getDefaultSubGroupId()), merge$rw(rewrites, local.getVoiceInputGroupId()), merge$rw(rewrites, local.getVoiceOutputGroupId()), merge$rw(rewrites, local.getVisionGroupId()), CollectionsKt.toMutableList(SubAgentRoster.INSTANCE.normalize(subAgents, log)), CollectionsKt.toMutableList(agentEntries), CollectionsKt.toMutableList(agentGroups), 0L, 2048, (Object) null);
        return new Result(merged, rewrites, added, updated, instancesAdded, instancesChanged, groupsAdded, groupsChanged);
    }

    private static final String merge$localKey(Map<String, String> map, String id) {
        String str = map.get(id);
        return str == null ? id : str;
    }

    private static final String merge$remoteKey(Map<String, String> map, String id) {
        String str = map.get(id);
        return str == null ? id : str;
    }

    private static final String merge$rw(LinkedHashMap<String, String> linkedHashMap, String id) {
        if (id == null) {
            return null;
        }
        String str = linkedHashMap.get(id);
        return str == null ? id : str;
    }

    private final ModelGroup backupWins(ModelGroup backup, ModelGroup local) {
        List members = CollectionsKt.toMutableList(CollectionsKt.distinct(backup.getMemberEntryIds()));
        for (Object obj : local.getMemberEntryIds()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String m = (String) obj;
            if (!members.contains(m)) {
                members.add(m);
            }
        }
        return ModelGroup.copy$default(backup, local.getId(), (String) null, members, (RoutingStrategy) null, (FallbackStrategy) null, (ThinkingLevel) null, (Integer) null, (Integer) null, 250, (Object) null);
    }

    public final String rewriteBindingJson(String binding, Map<String, String> rewrites) {
        Object obj;
        String to;
        Intrinsics.checkNotNullParameter(rewrites, "rewrites");
        String str = binding;
        if ((str == null || StringsKt.isBlank(str)) || rewrites.isEmpty()) {
            return binding;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            BackupProviderMerge backupProviderMerge = this;
            obj = kotlin.Result.constructor-impl(new JSONObject(binding));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject o = (JSONObject) obj;
        return (o == null || !Intrinsics.areEqual(o.optString("type"), "group") || (to = rewrites.get(o.optString("groupId"))) == null) ? binding : o.put("groupId", to).toString();
    }

    public final String rewriteLegacyModelId(String modelId, Map<String, String> rewrites) {
        String to;
        Intrinsics.checkNotNullParameter(rewrites, "rewrites");
        return (modelId == null || !StringsKt.startsWith$default(modelId, "group:", false, 2, (Object) null) || (to = rewrites.get(StringsKt.removePrefix(modelId, "group:"))) == null) ? modelId : "group:" + to;
    }

    public final List<SubAgentDefinition> rewriteSubAgents(List<SubAgentDefinition> agents, Map<String, String> rewrites) {
        Intrinsics.checkNotNullParameter(agents, "agents");
        Intrinsics.checkNotNullParameter(rewrites, "rewrites");
        if (rewrites.isEmpty()) {
            return agents;
        }
        List<SubAgentDefinition> $this$map$iv = agents;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            SubAgentDefinition a = (SubAgentDefinition) item$iv$iv;
            String it = a.getModelGroupId();
            String to = it != null ? rewrites.get(it) : null;
            destination$iv$iv.add(to == null ? a : SubAgentDefinition.copy$default(a, (String) null, (String) null, (String) null, (String) null, to, (ThinkingLevel) null, false, 0, 0L, 495, (Object) null));
        }
        return (List) destination$iv$iv;
    }
}
