package com.mibot.core.teach;

import com.mibot.core.observation.ObservationKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Teach.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\u00020\u0001:\u000278BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bc\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003JW\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u0012HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00069"}, d2 = {"Lcom/mibot/core/teach/TeachSession;", "", "id", "", "goal", "phase", "Lcom/mibot/core/teach/TeachPhase;", "steps", "", "Lcom/mibot/core/teach/TeachStep;", "truncated", "", "draftId", "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/teach/TeachPhase;Ljava/util/List;ZLjava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/mibot/core/teach/TeachPhase;Ljava/util/List;ZLjava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getGoal", "getPhase", "()Lcom/mibot/core/teach/TeachPhase;", "getSteps", "()Ljava/util/List;", "getTruncated", "()Z", "getDraftId", "getUpdatedAt", "()J", "step", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TeachSession {
    private final String draftId;
    private final String goal;
    private final String id;
    private final TeachPhase phase;
    private final List<TeachStep> steps;
    private final boolean truncated;
    private final long updatedAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, TeachPhase.INSTANCE.serializer(), new ArrayListSerializer(TeachStep$$serializer.INSTANCE), null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TeachPhase getPhase() {
        return this.phase;
    }

    public final List<TeachStep> component4() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDraftId() {
        return this.draftId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final TeachSession copy(String id, String goal, TeachPhase phase, List<TeachStep> steps, boolean truncated, String draftId, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(steps, "steps");
        return new TeachSession(id, goal, phase, steps, truncated, draftId, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachSession)) {
            return false;
        }
        TeachSession teachSession = (TeachSession) other;
        return Intrinsics.areEqual(this.id, teachSession.id) && Intrinsics.areEqual(this.goal, teachSession.goal) && this.phase == teachSession.phase && Intrinsics.areEqual(this.steps, teachSession.steps) && this.truncated == teachSession.truncated && Intrinsics.areEqual(this.draftId, teachSession.draftId) && this.updatedAt == teachSession.updatedAt;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.goal.hashCode()) * 31) + this.phase.hashCode()) * 31) + this.steps.hashCode()) * 31) + Boolean.hashCode(this.truncated)) * 31) + (this.draftId == null ? 0 : this.draftId.hashCode())) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "TeachSession(id=" + this.id + ", goal=" + this.goal + ", phase=" + this.phase + ", steps=" + this.steps + ", truncated=" + this.truncated + ", draftId=" + this.draftId + ", updatedAt=" + this.updatedAt + ")";
    }

    /* JADX INFO: compiled from: Teach.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/teach/TeachSession$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/teach/TeachSession;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TeachSession> serializer() {
            return TeachSession$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TeachSession(int seen0, String id, String goal, TeachPhase phase, List steps, boolean truncated, String draftId, long updatedAt, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, TeachSession$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.goal = goal;
        this.phase = phase;
        if ((seen0 & 8) == 0) {
            this.steps = CollectionsKt.emptyList();
        } else {
            this.steps = steps;
        }
        if ((seen0 & 16) == 0) {
            this.truncated = false;
        } else {
            this.truncated = truncated;
        }
        if ((seen0 & 32) == 0) {
            this.draftId = null;
        } else {
            this.draftId = draftId;
        }
        if ((seen0 & 64) == 0) {
            this.updatedAt = 0L;
        } else {
            this.updatedAt = updatedAt;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TeachSession self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.goal);
        output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.phase);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.steps, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.steps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.truncated) {
            output.encodeBooleanElement(serialDesc, 4, self.truncated);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.draftId != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.draftId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.updatedAt != 0) {
            output.encodeLongElement(serialDesc, 6, self.updatedAt);
        }
    }

    public TeachSession(String id, String goal, TeachPhase phase, List<TeachStep> steps, boolean truncated, String draftId, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.id = id;
        this.goal = goal;
        this.phase = phase;
        this.steps = steps;
        this.truncated = truncated;
        this.draftId = draftId;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ TeachSession(String str, String str2, TeachPhase teachPhase, List list, boolean z, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, teachPhase, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? 0L : j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final TeachPhase getPhase() {
        return this.phase;
    }

    public final List<TeachStep> getSteps() {
        return this.steps;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final String getDraftId() {
        return this.draftId;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final TeachStep step(int id) {
        Object next;
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            next = it.next();
            TeachStep it2 = (TeachStep) next;
            if (it2.getId() == id) {
                return (TeachStep) next;
            }
        }
        next = null;
        return (TeachStep) next;
    }
}
