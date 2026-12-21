package com.mibot.core.child;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\rHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/mibot/core/child/ChildRecord;", "", "id", "", "parentId", "phase", "Lcom/mibot/core/child/ChildPhase;", "result", "atMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/child/ChildPhase;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/child/ChildPhase;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getParentId", "getPhase", "()Lcom/mibot/core/child/ChildPhase;", "getResult", "getAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class ChildRecord {
    private final long atMs;
    private final String id;
    private final String parentId;
    private final ChildPhase phase;
    private final String result;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, ChildPhase.INSTANCE.serializer(), null, null};

    public static /* synthetic */ ChildRecord copy$default(ChildRecord childRecord, String str, String str2, ChildPhase childPhase, String str3, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = childRecord.id;
        }
        if ((i & 2) != 0) {
            str2 = childRecord.parentId;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            childPhase = childRecord.phase;
        }
        ChildPhase childPhase2 = childPhase;
        if ((i & 8) != 0) {
            str3 = childRecord.result;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            j = childRecord.atMs;
        }
        return childRecord.copy(str, str4, childPhase2, str5, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChildPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    public final ChildRecord copy(String id, String parentId, ChildPhase phase, String result, long atMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new ChildRecord(id, parentId, phase, result, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildRecord)) {
            return false;
        }
        ChildRecord childRecord = (ChildRecord) other;
        return Intrinsics.areEqual(this.id, childRecord.id) && Intrinsics.areEqual(this.parentId, childRecord.parentId) && this.phase == childRecord.phase && Intrinsics.areEqual(this.result, childRecord.result) && this.atMs == childRecord.atMs;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.parentId.hashCode()) * 31) + this.phase.hashCode()) * 31) + (this.result == null ? 0 : this.result.hashCode())) * 31) + Long.hashCode(this.atMs);
    }

    public String toString() {
        return "ChildRecord(id=" + this.id + ", parentId=" + this.parentId + ", phase=" + this.phase + ", result=" + this.result + ", atMs=" + this.atMs + ")";
    }

    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/child/ChildRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/child/ChildRecord;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<ChildRecord> serializer() {
            return ChildRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ChildRecord(int seen0, String id, String parentId, ChildPhase phase, String result, long atMs, SerializationConstructorMarker serializationConstructorMarker) {
        if (23 != (seen0 & 23)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 23, ChildRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.parentId = parentId;
        this.phase = phase;
        if ((seen0 & 8) == 0) {
            this.result = null;
        } else {
            this.result = result;
        }
        this.atMs = atMs;
    }

    public ChildRecord(String id, String parentId, ChildPhase phase, String result, long atMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.id = id;
        this.parentId = parentId;
        this.phase = phase;
        this.result = result;
        this.atMs = atMs;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChildRecord(String str, String str2, ChildPhase childPhase, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        if ((i & 8) == 0) {
            str4 = str3;
        } else {
            str4 = null;
        }
        this(str, str2, childPhase, str4, j);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ChildRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.parentId);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.phase);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.result != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.result);
        }
        output.encodeLongElement(serialDesc, 4, self.atMs);
    }

    public final String getId() {
        return this.id;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final ChildPhase getPhase() {
        return this.phase;
    }

    public final long getAtMs() {
        return this.atMs;
    }

    public final String getResult() {
        return this.result;
    }
}
