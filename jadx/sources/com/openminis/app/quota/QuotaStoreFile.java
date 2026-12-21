package com.openminis.app.quota;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: QuotaPersistence.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000289Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0013\u0010\u0014B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0013\u0010\u0018J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003J\u0015\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010HÆ\u0003Jy\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\u0011HÖ\u0001J%\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\b7R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006:"}, d2 = {"Lcom/openminis/app/quota/QuotaStoreFile;", "", "version", "", "subjects", "", "Lcom/openminis/app/quota/QuotaSubject;", "pools", "Lcom/openminis/app/quota/QuotaPool;", "bindings", "Lcom/openminis/app/quota/QuotaPoolBinding;", "capabilities", "Lcom/openminis/app/quota/QuotaCapabilityRecord;", "summaries", "Lcom/openminis/app/quota/QuotaSnapshotSummary;", "instanceSubjects", "", "", "Lcom/openminis/app/quota/QuotaSubjectID;", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getSubjects", "()Ljava/util/List;", "getPools", "getBindings", "getCapabilities", "getSummaries", "getInstanceSubjects", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class QuotaStoreFile {
    public static final int CURRENT_VERSION = 1;
    private final List<QuotaPoolBinding> bindings;
    private final List<QuotaCapabilityRecord> capabilities;
    private final Map<String, QuotaSubjectID> instanceSubjects;
    private final List<QuotaPool> pools;
    private final List<QuotaSubject> subjects;
    private final List<QuotaSnapshotSummary> summaries;
    private final int version;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(QuotaSubject$$serializer.INSTANCE), new ArrayListSerializer(QuotaPool$$serializer.INSTANCE), new ArrayListSerializer(QuotaPoolBinding$$serializer.INSTANCE), new ArrayListSerializer(QuotaCapabilityRecord$$serializer.INSTANCE), new ArrayListSerializer(QuotaSnapshotSummary$$serializer.INSTANCE), new LinkedHashMapSerializer(StringSerializer.INSTANCE, QuotaSubjectID$$serializer.INSTANCE)};
    private static final Json json = JsonKt.Json$default((Json) null, new Function1() { // from class: com.openminis.app.quota.QuotaStoreFile$$ExternalSyntheticLambda0
        public final Object invoke(Object obj) {
            return QuotaStoreFile.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, (Object) null);

    public QuotaStoreFile() {
        this(0, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 127, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuotaStoreFile copy$default(QuotaStoreFile quotaStoreFile, int i, List list, List list2, List list3, List list4, List list5, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = quotaStoreFile.version;
        }
        if ((i2 & 2) != 0) {
            list = quotaStoreFile.subjects;
        }
        List list6 = list;
        if ((i2 & 4) != 0) {
            list2 = quotaStoreFile.pools;
        }
        List list7 = list2;
        if ((i2 & 8) != 0) {
            list3 = quotaStoreFile.bindings;
        }
        List list8 = list3;
        if ((i2 & 16) != 0) {
            list4 = quotaStoreFile.capabilities;
        }
        List list9 = list4;
        if ((i2 & 32) != 0) {
            list5 = quotaStoreFile.summaries;
        }
        List list10 = list5;
        if ((i2 & 64) != 0) {
            map = quotaStoreFile.instanceSubjects;
        }
        return quotaStoreFile.copy(i, list6, list7, list8, list9, list10, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    public final List<QuotaSubject> component2() {
        return this.subjects;
    }

    public final List<QuotaPool> component3() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> component4() {
        return this.bindings;
    }

    public final List<QuotaCapabilityRecord> component5() {
        return this.capabilities;
    }

    public final List<QuotaSnapshotSummary> component6() {
        return this.summaries;
    }

    public final Map<String, QuotaSubjectID> component7() {
        return this.instanceSubjects;
    }

    public final QuotaStoreFile copy(int version, List<QuotaSubject> subjects, List<QuotaPool> pools, List<QuotaPoolBinding> bindings, List<QuotaCapabilityRecord> capabilities, List<QuotaSnapshotSummary> summaries, Map<String, QuotaSubjectID> instanceSubjects) {
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(bindings, "bindings");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(summaries, "summaries");
        Intrinsics.checkNotNullParameter(instanceSubjects, "instanceSubjects");
        return new QuotaStoreFile(version, subjects, pools, bindings, capabilities, summaries, instanceSubjects);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuotaStoreFile)) {
            return false;
        }
        QuotaStoreFile quotaStoreFile = (QuotaStoreFile) other;
        return this.version == quotaStoreFile.version && Intrinsics.areEqual(this.subjects, quotaStoreFile.subjects) && Intrinsics.areEqual(this.pools, quotaStoreFile.pools) && Intrinsics.areEqual(this.bindings, quotaStoreFile.bindings) && Intrinsics.areEqual(this.capabilities, quotaStoreFile.capabilities) && Intrinsics.areEqual(this.summaries, quotaStoreFile.summaries) && Intrinsics.areEqual(this.instanceSubjects, quotaStoreFile.instanceSubjects);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.version) * 31) + this.subjects.hashCode()) * 31) + this.pools.hashCode()) * 31) + this.bindings.hashCode()) * 31) + this.capabilities.hashCode()) * 31) + this.summaries.hashCode()) * 31) + this.instanceSubjects.hashCode();
    }

    public String toString() {
        return "QuotaStoreFile(version=" + this.version + ", subjects=" + this.subjects + ", pools=" + this.pools + ", bindings=" + this.bindings + ", capabilities=" + this.capabilities + ", summaries=" + this.summaries + ", instanceSubjects=" + this.instanceSubjects + ")";
    }

    public /* synthetic */ QuotaStoreFile(int seen0, int version, List subjects, List pools, List bindings, List capabilities, List summaries, Map instanceSubjects, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            this.version = 1;
        } else {
            this.version = version;
        }
        if ((seen0 & 2) == 0) {
            this.subjects = CollectionsKt.emptyList();
        } else {
            this.subjects = subjects;
        }
        if ((seen0 & 4) == 0) {
            this.pools = CollectionsKt.emptyList();
        } else {
            this.pools = pools;
        }
        if ((seen0 & 8) == 0) {
            this.bindings = CollectionsKt.emptyList();
        } else {
            this.bindings = bindings;
        }
        if ((seen0 & 16) == 0) {
            this.capabilities = CollectionsKt.emptyList();
        } else {
            this.capabilities = capabilities;
        }
        if ((seen0 & 32) == 0) {
            this.summaries = CollectionsKt.emptyList();
        } else {
            this.summaries = summaries;
        }
        if ((seen0 & 64) == 0) {
            this.instanceSubjects = MapsKt.emptyMap();
        } else {
            this.instanceSubjects = instanceSubjects;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(QuotaStoreFile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        SerializationStrategy[] serializationStrategyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.version != 1) {
            output.encodeIntElement(serialDesc, 0, self.version);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.subjects, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, serializationStrategyArr[1], self.subjects);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.pools, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, serializationStrategyArr[2], self.pools);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.bindings, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, serializationStrategyArr[3], self.bindings);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.capabilities, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, serializationStrategyArr[4], self.capabilities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.summaries, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, serializationStrategyArr[5], self.summaries);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.instanceSubjects, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 6, serializationStrategyArr[6], self.instanceSubjects);
        }
    }

    public QuotaStoreFile(int version, List<QuotaSubject> list, List<QuotaPool> list2, List<QuotaPoolBinding> list3, List<QuotaCapabilityRecord> list4, List<QuotaSnapshotSummary> list5, Map<String, QuotaSubjectID> map) {
        Intrinsics.checkNotNullParameter(list, "subjects");
        Intrinsics.checkNotNullParameter(list2, "pools");
        Intrinsics.checkNotNullParameter(list3, "bindings");
        Intrinsics.checkNotNullParameter(list4, "capabilities");
        Intrinsics.checkNotNullParameter(list5, "summaries");
        Intrinsics.checkNotNullParameter(map, "instanceSubjects");
        this.version = version;
        this.subjects = list;
        this.pools = list2;
        this.bindings = list3;
        this.capabilities = list4;
        this.summaries = list5;
        this.instanceSubjects = map;
    }

    public /* synthetic */ QuotaStoreFile(int i, List list, List list2, List list3, List list4, List list5, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 64) != 0 ? MapsKt.emptyMap() : map);
    }

    public final int getVersion() {
        return this.version;
    }

    public final List<QuotaSubject> getSubjects() {
        return this.subjects;
    }

    public final List<QuotaPool> getPools() {
        return this.pools;
    }

    public final List<QuotaPoolBinding> getBindings() {
        return this.bindings;
    }

    public final List<QuotaCapabilityRecord> getCapabilities() {
        return this.capabilities;
    }

    public final List<QuotaSnapshotSummary> getSummaries() {
        return this.summaries;
    }

    public final Map<String, QuotaSubjectID> getInstanceSubjects() {
        return this.instanceSubjects;
    }

    /* JADX INFO: compiled from: QuotaPersistence.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\tJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/quota/QuotaStoreFile$Companion;", "", "<init>", "()V", "CURRENT_VERSION", "", "json", "Lkotlinx/serialization/json/Json;", "encode", "", "file", "Lcom/openminis/app/quota/QuotaStoreFile;", "decode", "text", "serializer", "Lkotlinx/serialization/KSerializer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<QuotaStoreFile> serializer() {
            return new GeneratedSerializer<QuotaStoreFile>() { // from class: com.openminis.app.quota.QuotaStoreFile$$serializer
                private static final SerialDescriptor descriptor;
                public static final int $stable = 8;

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    SerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.quota.QuotaStoreFile", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap kotlinx.serialization.KSerializer<com.openminis.app.quota.QuotaStoreFile>:0x0002: SGET  A[WRAPPED] (LINE:42) com.openminis.app.quota.QuotaStoreFile$$serializer.INSTANCE com.openminis.app.quota.QuotaStoreFile$$serializer)
                         (LINE:42) in method: com.openminis.app.quota.QuotaStoreFile.Companion.serializer():kotlinx.serialization.KSerializer<com.openminis.app.quota.QuotaStoreFile>, file: /tmp/omega108dex/classes32.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:348)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0014: CONSTRUCTOR (r0v2 'pluginGeneratedSerialDescriptor' kotlinx.serialization.descriptors.SerialDescriptor) = 
                          ("com.openminis.app.quota.QuotaStoreFile")
                          (wrap com.openminis.app.quota.QuotaStoreFile$$serializer:0x000d: SGET  A[WRAPPED] com.openminis.app.quota.QuotaStoreFile$$serializer.INSTANCE com.openminis.app.quota.QuotaStoreFile$$serializer)
                          (7 int)
                         A[DECLARE_VAR] (LINE:31) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.openminis.app.quota.QuotaStoreFile$$serializer.<clinit>():void, file: /tmp/omega108dex/classes32.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.openminis.app.quota.QuotaStoreFile$$serializer
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                        	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:782)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.openminis.app.quota.QuotaStoreFile$$serializer r0 = com.openminis.app.quota.QuotaStoreFile$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.quota.QuotaStoreFile.Companion.serializer():kotlinx.serialization.KSerializer");
                }

                public final String encode(QuotaStoreFile file) {
                    Intrinsics.checkNotNullParameter(file, "file");
                    return QuotaStoreFile.json.encodeToString(serializer(), file);
                }

                public final QuotaStoreFile decode(String text) {
                    Object obj;
                    Intrinsics.checkNotNullParameter(text, "text");
                    try {
                        Result.Companion companion = Result.Companion;
                        Companion $this$decode_u24lambda_u240 = this;
                        obj = Result.constructor-impl((QuotaStoreFile) QuotaStoreFile.json.decodeFromString($this$decode_u24lambda_u240.serializer(), text));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    QuotaStoreFile file = (QuotaStoreFile) obj;
                    if (file == null) {
                        return null;
                    }
                    if (file.getVersion() <= 1) {
                        return file;
                    }
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit json$lambda$0(JsonBuilder $this$Json) {
                Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
                $this$Json.setIgnoreUnknownKeys(true);
                $this$Json.setExplicitNulls(false);
                $this$Json.setEncodeDefaults(true);
                $this$Json.setAllowStructuredMapKeys(true);
                return Unit.INSTANCE;
            }
        }
