package com.openminis.app.data.model;

import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ProviderConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002GHBa\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011Bq\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u00107\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010*Jj\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u000eHÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001J%\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\bFR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,¨\u0006I"}, d2 = {"Lcom/openminis/app/data/model/ModelGroup;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "memberEntryIds", "", "strategy", "Lcom/openminis/app/data/model/RoutingStrategy;", "fallbackStrategy", "Lcom/openminis/app/data/model/FallbackStrategy;", "defaultThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "contextLimitTokens", "", "lastContextLimitTokens", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/data/model/RoutingStrategy;Lcom/openminis/app/data/model/FallbackStrategy;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/data/model/RoutingStrategy;Lcom/openminis/app/data/model/FallbackStrategy;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getMemberEntryIds", "()Ljava/util/List;", "getStrategy", "()Lcom/openminis/app/data/model/RoutingStrategy;", "setStrategy", "(Lcom/openminis/app/data/model/RoutingStrategy;)V", "getFallbackStrategy", "()Lcom/openminis/app/data/model/FallbackStrategy;", "setFallbackStrategy", "(Lcom/openminis/app/data/model/FallbackStrategy;)V", "getDefaultThinkingLevel", "()Lcom/openminis/app/data/model/ThinkingLevel;", "setDefaultThinkingLevel", "(Lcom/openminis/app/data/model/ThinkingLevel;)V", "getContextLimitTokens", "()Ljava/lang/Integer;", "setContextLimitTokens", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getLastContextLimitTokens", "setLastContextLimitTokens", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/data/model/RoutingStrategy;Lcom/openminis/app/data/model/FallbackStrategy;Lcom/openminis/app/data/model/ThinkingLevel;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/data/model/ModelGroup;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ModelGroup {
    private Integer contextLimitTokens;
    private ThinkingLevel defaultThinkingLevel;
    private FallbackStrategy fallbackStrategy;
    private final String id;
    private Integer lastContextLimitTokens;
    private final List<String> memberEntryIds;
    private String name;
    private RoutingStrategy strategy;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), RoutingStrategy.INSTANCE.serializer(), FallbackStrategy.INSTANCE.serializer(), null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component3() {
        return this.memberEntryIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RoutingStrategy getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FallbackStrategy getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ThinkingLevel getDefaultThinkingLevel() {
        return this.defaultThinkingLevel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getContextLimitTokens() {
        return this.contextLimitTokens;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getLastContextLimitTokens() {
        return this.lastContextLimitTokens;
    }

    public final ModelGroup copy(String id, String name, List<String> memberEntryIds, RoutingStrategy strategy, FallbackStrategy fallbackStrategy, ThinkingLevel defaultThinkingLevel, Integer contextLimitTokens, Integer lastContextLimitTokens) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(memberEntryIds, "memberEntryIds");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        return new ModelGroup(id, name, memberEntryIds, strategy, fallbackStrategy, defaultThinkingLevel, contextLimitTokens, lastContextLimitTokens);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelGroup)) {
            return false;
        }
        ModelGroup modelGroup = (ModelGroup) other;
        return Intrinsics.areEqual(this.id, modelGroup.id) && Intrinsics.areEqual(this.name, modelGroup.name) && Intrinsics.areEqual(this.memberEntryIds, modelGroup.memberEntryIds) && this.strategy == modelGroup.strategy && this.fallbackStrategy == modelGroup.fallbackStrategy && this.defaultThinkingLevel == modelGroup.defaultThinkingLevel && Intrinsics.areEqual(this.contextLimitTokens, modelGroup.contextLimitTokens) && Intrinsics.areEqual(this.lastContextLimitTokens, modelGroup.lastContextLimitTokens);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.memberEntryIds.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.fallbackStrategy.hashCode()) * 31) + (this.defaultThinkingLevel == null ? 0 : this.defaultThinkingLevel.hashCode())) * 31) + (this.contextLimitTokens == null ? 0 : this.contextLimitTokens.hashCode())) * 31) + (this.lastContextLimitTokens != null ? this.lastContextLimitTokens.hashCode() : 0);
    }

    public String toString() {
        return "ModelGroup(id=" + this.id + ", name=" + this.name + ", memberEntryIds=" + this.memberEntryIds + ", strategy=" + this.strategy + ", fallbackStrategy=" + this.fallbackStrategy + ", defaultThinkingLevel=" + this.defaultThinkingLevel + ", contextLimitTokens=" + this.contextLimitTokens + ", lastContextLimitTokens=" + this.lastContextLimitTokens + ")";
    }

    /* JADX INFO: compiled from: ProviderConfig.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/data/model/ModelGroup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/data/model/ModelGroup;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ModelGroup> serializer() {
            return ModelGroup$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ModelGroup(int seen0, String id, String name, List memberEntryIds, RoutingStrategy strategy, FallbackStrategy fallbackStrategy, ThinkingLevel defaultThinkingLevel, Integer contextLimitTokens, Integer lastContextLimitTokens, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (seen0 & 2)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 2, ModelGroup$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.id = UUID.randomUUID().toString();
        } else {
            this.id = id;
        }
        this.name = name;
        if ((seen0 & 4) == 0) {
            this.memberEntryIds = new ArrayList();
        } else {
            this.memberEntryIds = memberEntryIds;
        }
        if ((seen0 & 8) == 0) {
            this.strategy = RoutingStrategy.fallback;
        } else {
            this.strategy = strategy;
        }
        if ((seen0 & 16) == 0) {
            this.fallbackStrategy = FallbackStrategy.f142default;
        } else {
            this.fallbackStrategy = fallbackStrategy;
        }
        if ((seen0 & 32) == 0) {
            this.defaultThinkingLevel = null;
        } else {
            this.defaultThinkingLevel = defaultThinkingLevel;
        }
        if ((seen0 & 64) == 0) {
            this.contextLimitTokens = null;
        } else {
            this.contextLimitTokens = contextLimitTokens;
        }
        if ((seen0 & 128) == 0) {
            this.lastContextLimitTokens = null;
        } else {
            this.lastContextLimitTokens = lastContextLimitTokens;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_githubDebug(ModelGroup self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.memberEntryIds, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.memberEntryIds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.strategy != RoutingStrategy.fallback) {
            output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.strategy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.fallbackStrategy != FallbackStrategy.f142default) {
            output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.fallbackStrategy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.defaultThinkingLevel != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, ThinkingLevelSerializer.INSTANCE, self.defaultThinkingLevel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.contextLimitTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.contextLimitTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.lastContextLimitTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, IntSerializer.INSTANCE, self.lastContextLimitTokens);
        }
    }

    public ModelGroup(String id, String name, List<String> memberEntryIds, RoutingStrategy strategy, FallbackStrategy fallbackStrategy, ThinkingLevel defaultThinkingLevel, Integer contextLimitTokens, Integer lastContextLimitTokens) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(memberEntryIds, "memberEntryIds");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        this.id = id;
        this.name = name;
        this.memberEntryIds = memberEntryIds;
        this.strategy = strategy;
        this.fallbackStrategy = fallbackStrategy;
        this.defaultThinkingLevel = defaultThinkingLevel;
        this.contextLimitTokens = contextLimitTokens;
        this.lastContextLimitTokens = lastContextLimitTokens;
    }

    public /* synthetic */ ModelGroup(String str, String str2, List list, RoutingStrategy routingStrategy, FallbackStrategy fallbackStrategy, ThinkingLevel thinkingLevel, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? new ArrayList() : list, (i & 8) != 0 ? RoutingStrategy.fallback : routingStrategy, (i & 16) != 0 ? FallbackStrategy.f142default : fallbackStrategy, (i & 32) != 0 ? null : thinkingLevel, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final List<String> getMemberEntryIds() {
        return this.memberEntryIds;
    }

    public final RoutingStrategy getStrategy() {
        return this.strategy;
    }

    public final void setStrategy(RoutingStrategy routingStrategy) {
        Intrinsics.checkNotNullParameter(routingStrategy, "<set-?>");
        this.strategy = routingStrategy;
    }

    public final FallbackStrategy getFallbackStrategy() {
        return this.fallbackStrategy;
    }

    public final void setFallbackStrategy(FallbackStrategy fallbackStrategy) {
        Intrinsics.checkNotNullParameter(fallbackStrategy, "<set-?>");
        this.fallbackStrategy = fallbackStrategy;
    }

    public final ThinkingLevel getDefaultThinkingLevel() {
        return this.defaultThinkingLevel;
    }

    public final void setDefaultThinkingLevel(ThinkingLevel thinkingLevel) {
        this.defaultThinkingLevel = thinkingLevel;
    }

    public final Integer getContextLimitTokens() {
        return this.contextLimitTokens;
    }

    public final void setContextLimitTokens(Integer num) {
        this.contextLimitTokens = num;
    }

    public final Integer getLastContextLimitTokens() {
        return this.lastContextLimitTokens;
    }

    public final void setLastContextLimitTokens(Integer num) {
        this.lastContextLimitTokens = num;
    }
}
