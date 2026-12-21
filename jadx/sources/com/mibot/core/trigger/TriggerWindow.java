package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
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

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fBQ\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u000eHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013¨\u00063"}, d2 = {"Lcom/mibot/core/trigger/TriggerWindow;", "", "triggerId", "", "dueAtMs", "", "claimedAtMs", "missedIntervals", "state", "Lcom/mibot/core/trigger/TriggerWindowState;", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;JJJLcom/mibot/core/trigger/TriggerWindowState;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JJJLcom/mibot/core/trigger/TriggerWindowState;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTriggerId", "()Ljava/lang/String;", "getDueAtMs", "()J", "getClaimedAtMs", "getMissedIntervals", "getState", "()Lcom/mibot/core/trigger/TriggerWindowState;", "getReason", "key", "getKey", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TriggerWindow {
    private final long claimedAtMs;
    private final long dueAtMs;
    private final long missedIntervals;
    private final String reason;
    private final TriggerWindowState state;
    private final String triggerId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, TriggerWindowState.INSTANCE.serializer(), null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTriggerId() {
        return this.triggerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getDueAtMs() {
        return this.dueAtMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getClaimedAtMs() {
        return this.claimedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getMissedIntervals() {
        return this.missedIntervals;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TriggerWindowState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final TriggerWindow copy(String triggerId, long dueAtMs, long claimedAtMs, long missedIntervals, TriggerWindowState state, String reason) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(state, "state");
        return new TriggerWindow(triggerId, dueAtMs, claimedAtMs, missedIntervals, state, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerWindow)) {
            return false;
        }
        TriggerWindow triggerWindow = (TriggerWindow) other;
        return Intrinsics.areEqual(this.triggerId, triggerWindow.triggerId) && this.dueAtMs == triggerWindow.dueAtMs && this.claimedAtMs == triggerWindow.claimedAtMs && this.missedIntervals == triggerWindow.missedIntervals && this.state == triggerWindow.state && Intrinsics.areEqual(this.reason, triggerWindow.reason);
    }

    public int hashCode() {
        return (((((((((this.triggerId.hashCode() * 31) + Long.hashCode(this.dueAtMs)) * 31) + Long.hashCode(this.claimedAtMs)) * 31) + Long.hashCode(this.missedIntervals)) * 31) + this.state.hashCode()) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
    }

    public String toString() {
        return "TriggerWindow(triggerId=" + this.triggerId + ", dueAtMs=" + this.dueAtMs + ", claimedAtMs=" + this.claimedAtMs + ", missedIntervals=" + this.missedIntervals + ", state=" + this.state + ", reason=" + this.reason + ")";
    }

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/trigger/TriggerWindow$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/trigger/TriggerWindow;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TriggerWindow> serializer() {
            return TriggerWindow$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TriggerWindow(int seen0, String triggerId, long dueAtMs, long claimedAtMs, long missedIntervals, TriggerWindowState state, String reason, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (seen0 & 7)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 7, TriggerWindow$$serializer.INSTANCE.getDescriptor());
        }
        this.triggerId = triggerId;
        this.dueAtMs = dueAtMs;
        this.claimedAtMs = claimedAtMs;
        if ((seen0 & 8) == 0) {
            this.missedIntervals = 0L;
        } else {
            this.missedIntervals = missedIntervals;
        }
        if ((seen0 & 16) == 0) {
            this.state = TriggerWindowState.Claimed;
        } else {
            this.state = state;
        }
        if ((seen0 & 32) == 0) {
            this.reason = null;
        } else {
            this.reason = reason;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TriggerWindow self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.triggerId);
        output.encodeLongElement(serialDesc, 1, self.dueAtMs);
        output.encodeLongElement(serialDesc, 2, self.claimedAtMs);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.missedIntervals != 0) {
            output.encodeLongElement(serialDesc, 3, self.missedIntervals);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.state != TriggerWindowState.Claimed) {
            output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.state);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.reason != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.reason);
        }
    }

    public TriggerWindow(String triggerId, long dueAtMs, long claimedAtMs, long missedIntervals, TriggerWindowState state, String reason) {
        Intrinsics.checkNotNullParameter(triggerId, "triggerId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.triggerId = triggerId;
        this.dueAtMs = dueAtMs;
        this.claimedAtMs = claimedAtMs;
        this.missedIntervals = missedIntervals;
        this.state = state;
        this.reason = reason;
    }

    public /* synthetic */ TriggerWindow(String str, long j, long j2, long j3, TriggerWindowState triggerWindowState, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, (i & 8) != 0 ? 0L : j3, (i & 16) != 0 ? TriggerWindowState.Claimed : triggerWindowState, (i & 32) != 0 ? null : str2);
    }

    public final String getTriggerId() {
        return this.triggerId;
    }

    public final long getDueAtMs() {
        return this.dueAtMs;
    }

    public final long getClaimedAtMs() {
        return this.claimedAtMs;
    }

    public final long getMissedIntervals() {
        return this.missedIntervals;
    }

    public final TriggerWindowState getState() {
        return this.state;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getKey() {
        return this.triggerId + ":" + this.dueAtMs;
    }
}
