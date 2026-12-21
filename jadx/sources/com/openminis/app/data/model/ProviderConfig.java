package com.openminis.app.data.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.compress.archivers.zip.UnixStat;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 O2\u00020\u0001:\u0002OPB\u00ad\u0001\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016B\u00ad\u0001\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0015\u0010\u001bJ\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00108\u001a\u00020\u0018H\u0016J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0014HÆ\u0003J¯\u0001\u0010E\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\t\u0010F\u001a\u00020\nHÖ\u0001J%\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0001¢\u0006\u0002\bNR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001dR$\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006Q"}, d2 = {"Lcom/openminis/app/data/model/ProviderConfig;", "", "instances", "", "Lcom/openminis/app/data/model/ProviderInstance;", "modelEntries", "Lcom/openminis/app/data/model/ModelEntry;", "modelGroups", "Lcom/openminis/app/data/model/ModelGroup;", "defaultPrimaryGroupId", "", "defaultSubGroupId", "voiceInputGroupId", "voiceOutputGroupId", "visionGroupId", "subAgents", "Lcom/openminis/app/data/model/SubAgentDefinition;", "agentLoopModelEntryIds", "agentLoopGroupIds", "revision", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstances", "()Ljava/util/List;", "getModelEntries", "getModelGroups", "getDefaultPrimaryGroupId", "()Ljava/lang/String;", "setDefaultPrimaryGroupId", "(Ljava/lang/String;)V", "getDefaultSubGroupId", "setDefaultSubGroupId", "getVoiceInputGroupId", "setVoiceInputGroupId", "getVoiceOutputGroupId", "setVoiceOutputGroupId", "getVisionGroupId", "setVisionGroupId", "getSubAgents", "getAgentLoopModelEntryIds", "getAgentLoopGroupIds", "getRevision$annotations", "()V", "getRevision", "()J", "setRevision", "(J)V", "equals", "", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "Companion", "$serializer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ProviderConfig {
    private final List<String> agentLoopGroupIds;
    private final List<String> agentLoopModelEntryIds;
    private String defaultPrimaryGroupId;
    private String defaultSubGroupId;
    private final List<ProviderInstance> instances;
    private final List<ModelEntry> modelEntries;
    private final List<ModelGroup> modelGroups;
    private long revision;
    private final List<SubAgentDefinition> subAgents;
    private String visionGroupId;
    private String voiceInputGroupId;
    private String voiceOutputGroupId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {new ArrayListSerializer(ProviderInstance$$serializer.INSTANCE), new ArrayListSerializer(ModelEntry$$serializer.INSTANCE), new ArrayListSerializer(ModelGroup$$serializer.INSTANCE), null, null, null, null, null, new ArrayListSerializer(SubAgentDefinition$$serializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE)};
    private static final AtomicLong revisionSeq = new AtomicLong(1);

    public ProviderConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
    }

    @Transient
    public static /* synthetic */ void getRevision$annotations() {
    }

    public final List<ProviderInstance> component1() {
        return this.instances;
    }

    public final List<String> component10() {
        return this.agentLoopModelEntryIds;
    }

    public final List<String> component11() {
        return this.agentLoopGroupIds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getRevision() {
        return this.revision;
    }

    public final List<ModelEntry> component2() {
        return this.modelEntries;
    }

    public final List<ModelGroup> component3() {
        return this.modelGroups;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDefaultPrimaryGroupId() {
        return this.defaultPrimaryGroupId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDefaultSubGroupId() {
        return this.defaultSubGroupId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVoiceInputGroupId() {
        return this.voiceInputGroupId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVoiceOutputGroupId() {
        return this.voiceOutputGroupId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVisionGroupId() {
        return this.visionGroupId;
    }

    public final List<SubAgentDefinition> component9() {
        return this.subAgents;
    }

    public final ProviderConfig copy(List<ProviderInstance> instances, List<ModelEntry> modelEntries, List<ModelGroup> modelGroups, String defaultPrimaryGroupId, String defaultSubGroupId, String voiceInputGroupId, String voiceOutputGroupId, String visionGroupId, List<SubAgentDefinition> subAgents, List<String> agentLoopModelEntryIds, List<String> agentLoopGroupIds, long revision) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        Intrinsics.checkNotNullParameter(modelEntries, "modelEntries");
        Intrinsics.checkNotNullParameter(modelGroups, "modelGroups");
        Intrinsics.checkNotNullParameter(subAgents, "subAgents");
        Intrinsics.checkNotNullParameter(agentLoopModelEntryIds, "agentLoopModelEntryIds");
        Intrinsics.checkNotNullParameter(agentLoopGroupIds, "agentLoopGroupIds");
        return new ProviderConfig(instances, modelEntries, modelGroups, defaultPrimaryGroupId, defaultSubGroupId, voiceInputGroupId, voiceOutputGroupId, visionGroupId, subAgents, agentLoopModelEntryIds, agentLoopGroupIds, revision);
    }

    public String toString() {
        return "ProviderConfig(instances=" + this.instances + ", modelEntries=" + this.modelEntries + ", modelGroups=" + this.modelGroups + ", defaultPrimaryGroupId=" + this.defaultPrimaryGroupId + ", defaultSubGroupId=" + this.defaultSubGroupId + ", voiceInputGroupId=" + this.voiceInputGroupId + ", voiceOutputGroupId=" + this.voiceOutputGroupId + ", visionGroupId=" + this.visionGroupId + ", subAgents=" + this.subAgents + ", agentLoopModelEntryIds=" + this.agentLoopModelEntryIds + ", agentLoopGroupIds=" + this.agentLoopGroupIds + ", revision=" + this.revision + ")";
    }

    public /* synthetic */ ProviderConfig(int seen0, List instances, List modelEntries, List modelGroups, String defaultPrimaryGroupId, String defaultSubGroupId, String voiceInputGroupId, String voiceOutputGroupId, String visionGroupId, List subAgents, List agentLoopModelEntryIds, List agentLoopGroupIds, SerializationConstructorMarker serializationConstructorMarker) {
        if ((seen0 & 1) == 0) {
            this.instances = new ArrayList();
        } else {
            this.instances = instances;
        }
        if ((seen0 & 2) == 0) {
            this.modelEntries = new ArrayList();
        } else {
            this.modelEntries = modelEntries;
        }
        if ((seen0 & 4) == 0) {
            this.modelGroups = new ArrayList();
        } else {
            this.modelGroups = modelGroups;
        }
        if ((seen0 & 8) == 0) {
            this.defaultPrimaryGroupId = null;
        } else {
            this.defaultPrimaryGroupId = defaultPrimaryGroupId;
        }
        if ((seen0 & 16) == 0) {
            this.defaultSubGroupId = null;
        } else {
            this.defaultSubGroupId = defaultSubGroupId;
        }
        if ((seen0 & 32) == 0) {
            this.voiceInputGroupId = null;
        } else {
            this.voiceInputGroupId = voiceInputGroupId;
        }
        if ((seen0 & 64) == 0) {
            this.voiceOutputGroupId = null;
        } else {
            this.voiceOutputGroupId = voiceOutputGroupId;
        }
        if ((seen0 & 128) == 0) {
            this.visionGroupId = null;
        } else {
            this.visionGroupId = visionGroupId;
        }
        if ((seen0 & 256) == 0) {
            this.subAgents = new ArrayList();
        } else {
            this.subAgents = subAgents;
        }
        if ((seen0 & 512) == 0) {
            this.agentLoopModelEntryIds = new ArrayList();
        } else {
            this.agentLoopModelEntryIds = agentLoopModelEntryIds;
        }
        if ((seen0 & 1024) == 0) {
            this.agentLoopGroupIds = new ArrayList();
        } else {
            this.agentLoopGroupIds = agentLoopGroupIds;
        }
        this.revision = INSTANCE.nextRevision();
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ProviderConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.instances, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 0, kSerializerArr[0], self.instances);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.modelEntries, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.modelEntries);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.modelGroups, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.modelGroups);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.defaultPrimaryGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.defaultPrimaryGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.defaultSubGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.defaultSubGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.voiceInputGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.voiceInputGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.voiceOutputGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.voiceOutputGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.visionGroupId != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.visionGroupId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.subAgents, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 8, kSerializerArr[8], self.subAgents);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.agentLoopModelEntryIds, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 9, kSerializerArr[9], self.agentLoopModelEntryIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.agentLoopGroupIds, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 10, kSerializerArr[10], self.agentLoopGroupIds);
        }
    }

    public ProviderConfig(List<ProviderInstance> instances, List<ModelEntry> modelEntries, List<ModelGroup> modelGroups, String defaultPrimaryGroupId, String defaultSubGroupId, String voiceInputGroupId, String voiceOutputGroupId, String visionGroupId, List<SubAgentDefinition> subAgents, List<String> agentLoopModelEntryIds, List<String> agentLoopGroupIds, long revision) {
        Intrinsics.checkNotNullParameter(instances, "instances");
        Intrinsics.checkNotNullParameter(modelEntries, "modelEntries");
        Intrinsics.checkNotNullParameter(modelGroups, "modelGroups");
        Intrinsics.checkNotNullParameter(subAgents, "subAgents");
        Intrinsics.checkNotNullParameter(agentLoopModelEntryIds, "agentLoopModelEntryIds");
        Intrinsics.checkNotNullParameter(agentLoopGroupIds, "agentLoopGroupIds");
        this.instances = instances;
        this.modelEntries = modelEntries;
        this.modelGroups = modelGroups;
        this.defaultPrimaryGroupId = defaultPrimaryGroupId;
        this.defaultSubGroupId = defaultSubGroupId;
        this.voiceInputGroupId = voiceInputGroupId;
        this.voiceOutputGroupId = voiceOutputGroupId;
        this.visionGroupId = visionGroupId;
        this.subAgents = subAgents;
        this.agentLoopModelEntryIds = agentLoopModelEntryIds;
        this.agentLoopGroupIds = agentLoopGroupIds;
        this.revision = revision;
    }

    public /* synthetic */ ProviderConfig(List list, List list2, List list3, String str, String str2, String str3, String str4, String str5, List list4, List list5, List list6, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? new ArrayList() : list2, (i & 4) != 0 ? new ArrayList() : list3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) == 0 ? str5 : null, (i & 256) != 0 ? new ArrayList() : list4, (i & 512) != 0 ? new ArrayList() : list5, (i & 1024) != 0 ? new ArrayList() : list6, (i & 2048) != 0 ? INSTANCE.nextRevision() : j);
    }

    public final List<ProviderInstance> getInstances() {
        return this.instances;
    }

    public final List<ModelEntry> getModelEntries() {
        return this.modelEntries;
    }

    public final List<ModelGroup> getModelGroups() {
        return this.modelGroups;
    }

    public final String getDefaultPrimaryGroupId() {
        return this.defaultPrimaryGroupId;
    }

    public final void setDefaultPrimaryGroupId(String str) {
        this.defaultPrimaryGroupId = str;
    }

    public final String getDefaultSubGroupId() {
        return this.defaultSubGroupId;
    }

    public final void setDefaultSubGroupId(String str) {
        this.defaultSubGroupId = str;
    }

    public final String getVoiceInputGroupId() {
        return this.voiceInputGroupId;
    }

    public final void setVoiceInputGroupId(String str) {
        this.voiceInputGroupId = str;
    }

    public final String getVoiceOutputGroupId() {
        return this.voiceOutputGroupId;
    }

    public final void setVoiceOutputGroupId(String str) {
        this.voiceOutputGroupId = str;
    }

    public final String getVisionGroupId() {
        return this.visionGroupId;
    }

    public final void setVisionGroupId(String str) {
        this.visionGroupId = str;
    }

    public final List<SubAgentDefinition> getSubAgents() {
        return this.subAgents;
    }

    public final List<String> getAgentLoopModelEntryIds() {
        return this.agentLoopModelEntryIds;
    }

    public final List<String> getAgentLoopGroupIds() {
        return this.agentLoopGroupIds;
    }

    public final long getRevision() {
        return this.revision;
    }

    public final void setRevision(long j) {
        this.revision = j;
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/data/model/ProviderConfig$Companion;", "", "<init>", "()V", "revisionSeq", "Ljava/util/concurrent/atomic/AtomicLong;", "nextRevision", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ProviderConfig;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ProviderConfig> serializer() {
            return new GeneratedSerializer<ProviderConfig>() { // from class: com.openminis.app.data.model.ProviderConfig$$serializer
                private static final SerialDescriptor descriptor;
                public static final int $stable = 8;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.data.model.ProviderConfig", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.openminis.app.data.model.ProviderConfig$$serializer:0x0002: SGET  A[WRAPPED] (LINE:626) com.openminis.app.data.model.ProviderConfig$$serializer.INSTANCE com.openminis.app.data.model.ProviderConfig$$serializer)
                         (LINE:626) in method: com.openminis.app.data.model.ProviderConfig.Companion.serializer():kotlinx.serialization.KSerializer<com.openminis.app.data.model.ProviderConfig>, file: classes28.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0015: CONSTRUCTOR (r0v2 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.openminis.app.data.model.ProviderConfig")
                          (wrap com.openminis.app.data.model.ProviderConfig$$serializer:0x000d: SGET  A[WRAPPED] com.openminis.app.data.model.ProviderConfig$$serializer.INSTANCE com.openminis.app.data.model.ProviderConfig$$serializer)
                          (11 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:577) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.openminis.app.data.model.ProviderConfig$$serializer.<clinit>():void, file: classes28.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.openminis.app.data.model.ProviderConfig$$serializer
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
                        com.openminis.app.data.model.ProviderConfig$$serializer r0 = com.openminis.app.data.model.ProviderConfig$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.model.ProviderConfig.Companion.serializer():kotlinx.serialization.KSerializer");
                }

                public final long nextRevision() {
                    return ProviderConfig.revisionSeq.getAndIncrement();
                }
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProviderConfig) && this.revision == ((ProviderConfig) other).revision;
            }

            public int hashCode() {
                return Long.hashCode(this.revision);
            }
        }
