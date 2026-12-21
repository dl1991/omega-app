package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002^_BÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001b\u0010\u001cBÙ\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010 J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010J\u001a\u00020\u0015HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010O\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010(Jè\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020\u0013HÖ\u0001J\t\u0010U\u001a\u00020\u0003HÖ\u0001J%\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\H\u0001¢\u0006\u0002\b]R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b8\u0010(R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b;\u0010(R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010)\u001a\u0004\b<\u0010(¨\u0006`"}, d2 = {"Lcom/mibot/core/trigger/TriggerDefinition;", "", "id", "", "threadId", "goal", "nextAtMs", "", "intervalMs", "conditionGoal", "enabled", "", "idleOnly", "lastConditionMet", "reminderText", "calendarTime", "calendarZone", "calendarDays", "", "", "notifyWhen", "Lcom/mibot/core/trigger/ConditionNotify;", "cooldownMs", "lastValue", "baselineValue", "baselineAtMs", "lastFiredAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getThreadId", "getGoal", "getNextAtMs", "()J", "getIntervalMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getConditionGoal", "getEnabled", "()Z", "getIdleOnly", "getLastConditionMet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReminderText", "getCalendarTime", "getCalendarZone", "getCalendarDays", "()Ljava/util/List;", "getNotifyWhen", "()Lcom/mibot/core/trigger/ConditionNotify;", "getCooldownMs", "getLastValue", "getBaselineValue", "getBaselineAtMs", "getLastFiredAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/trigger/ConditionNotify;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/mibot/core/trigger/TriggerDefinition;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class TriggerDefinition {
    private final Long baselineAtMs;
    private final String baselineValue;
    private final List<Integer> calendarDays;
    private final String calendarTime;
    private final String calendarZone;
    private final String conditionGoal;
    private final Long cooldownMs;
    private final boolean enabled;
    private final String goal;
    private final String id;
    private final boolean idleOnly;
    private final Long intervalMs;
    private final Boolean lastConditionMet;
    private final Long lastFiredAtMs;
    private final String lastValue;
    private final long nextAtMs;
    private final ConditionNotify notifyWhen;
    private final String reminderText;
    private final String threadId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, new ArrayListSerializer(IntSerializer.INSTANCE), ConditionNotify.INSTANCE.serializer(), null, null, null, null, null};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getReminderText() {
        return this.reminderText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCalendarTime() {
        return this.calendarTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCalendarZone() {
        return this.calendarZone;
    }

    public final List<Integer> component13() {
        return this.calendarDays;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getCooldownMs() {
        return this.cooldownMs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLastValue() {
        return this.lastValue;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getBaselineValue() {
        return this.baselineValue;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getBaselineAtMs() {
        return this.baselineAtMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getNextAtMs() {
        return this.nextAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getIntervalMs() {
        return this.intervalMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getConditionGoal() {
        return this.conditionGoal;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIdleOnly() {
        return this.idleOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getLastConditionMet() {
        return this.lastConditionMet;
    }

    public final TriggerDefinition copy(String id, String threadId, String goal, long nextAtMs, Long intervalMs, String conditionGoal, boolean enabled, boolean idleOnly, Boolean lastConditionMet, String reminderText, String calendarTime, String calendarZone, List<Integer> calendarDays, ConditionNotify notifyWhen, Long cooldownMs, String lastValue, String baselineValue, Long baselineAtMs, Long lastFiredAtMs) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(calendarDays, "calendarDays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        return new TriggerDefinition(id, threadId, goal, nextAtMs, intervalMs, conditionGoal, enabled, idleOnly, lastConditionMet, reminderText, calendarTime, calendarZone, calendarDays, notifyWhen, cooldownMs, lastValue, baselineValue, baselineAtMs, lastFiredAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerDefinition)) {
            return false;
        }
        TriggerDefinition triggerDefinition = (TriggerDefinition) other;
        return Intrinsics.areEqual(this.id, triggerDefinition.id) && Intrinsics.areEqual(this.threadId, triggerDefinition.threadId) && Intrinsics.areEqual(this.goal, triggerDefinition.goal) && this.nextAtMs == triggerDefinition.nextAtMs && Intrinsics.areEqual(this.intervalMs, triggerDefinition.intervalMs) && Intrinsics.areEqual(this.conditionGoal, triggerDefinition.conditionGoal) && this.enabled == triggerDefinition.enabled && this.idleOnly == triggerDefinition.idleOnly && Intrinsics.areEqual(this.lastConditionMet, triggerDefinition.lastConditionMet) && Intrinsics.areEqual(this.reminderText, triggerDefinition.reminderText) && Intrinsics.areEqual(this.calendarTime, triggerDefinition.calendarTime) && Intrinsics.areEqual(this.calendarZone, triggerDefinition.calendarZone) && Intrinsics.areEqual(this.calendarDays, triggerDefinition.calendarDays) && this.notifyWhen == triggerDefinition.notifyWhen && Intrinsics.areEqual(this.cooldownMs, triggerDefinition.cooldownMs) && Intrinsics.areEqual(this.lastValue, triggerDefinition.lastValue) && Intrinsics.areEqual(this.baselineValue, triggerDefinition.baselineValue) && Intrinsics.areEqual(this.baselineAtMs, triggerDefinition.baselineAtMs) && Intrinsics.areEqual(this.lastFiredAtMs, triggerDefinition.lastFiredAtMs);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.threadId.hashCode()) * 31) + this.goal.hashCode()) * 31) + Long.hashCode(this.nextAtMs)) * 31) + (this.intervalMs == null ? 0 : this.intervalMs.hashCode())) * 31) + (this.conditionGoal == null ? 0 : this.conditionGoal.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.idleOnly)) * 31) + (this.lastConditionMet == null ? 0 : this.lastConditionMet.hashCode())) * 31) + (this.reminderText == null ? 0 : this.reminderText.hashCode())) * 31) + (this.calendarTime == null ? 0 : this.calendarTime.hashCode())) * 31) + (this.calendarZone == null ? 0 : this.calendarZone.hashCode())) * 31) + this.calendarDays.hashCode()) * 31) + this.notifyWhen.hashCode()) * 31) + (this.cooldownMs == null ? 0 : this.cooldownMs.hashCode())) * 31) + (this.lastValue == null ? 0 : this.lastValue.hashCode())) * 31) + (this.baselineValue == null ? 0 : this.baselineValue.hashCode())) * 31) + (this.baselineAtMs == null ? 0 : this.baselineAtMs.hashCode())) * 31) + (this.lastFiredAtMs != null ? this.lastFiredAtMs.hashCode() : 0);
    }

    public String toString() {
        return "TriggerDefinition(id=" + this.id + ", threadId=" + this.threadId + ", goal=" + this.goal + ", nextAtMs=" + this.nextAtMs + ", intervalMs=" + this.intervalMs + ", conditionGoal=" + this.conditionGoal + ", enabled=" + this.enabled + ", idleOnly=" + this.idleOnly + ", lastConditionMet=" + this.lastConditionMet + ", reminderText=" + this.reminderText + ", calendarTime=" + this.calendarTime + ", calendarZone=" + this.calendarZone + ", calendarDays=" + this.calendarDays + ", notifyWhen=" + this.notifyWhen + ", cooldownMs=" + this.cooldownMs + ", lastValue=" + this.lastValue + ", baselineValue=" + this.baselineValue + ", baselineAtMs=" + this.baselineAtMs + ", lastFiredAtMs=" + this.lastFiredAtMs + ")";
    }

    /* JADX INFO: compiled from: Triggers.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/trigger/TriggerDefinition$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/trigger/TriggerDefinition;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<TriggerDefinition> serializer() {
            return TriggerDefinition$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01aa  */
    public /* synthetic */ TriggerDefinition(int seen0, String id, String threadId, String goal, long nextAtMs, Long intervalMs, String conditionGoal, boolean enabled, boolean idleOnly, Boolean lastConditionMet, String reminderText, String calendarTime, String calendarZone, List calendarDays, ConditionNotify notifyWhen, Long cooldownMs, String lastValue, String baselineValue, Long baselineAtMs, Long lastFiredAtMs, SerializationConstructorMarker serializationConstructorMarker) {
        boolean z;
        boolean z2;
        if (15 != (seen0 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 15, TriggerDefinition$$serializer.INSTANCE.getDescriptor());
        }
        this.id = id;
        this.threadId = threadId;
        this.goal = goal;
        this.nextAtMs = nextAtMs;
        if ((seen0 & 16) == 0) {
            this.intervalMs = null;
        } else {
            this.intervalMs = intervalMs;
        }
        if ((seen0 & 32) == 0) {
            this.conditionGoal = null;
        } else {
            this.conditionGoal = conditionGoal;
        }
        if ((seen0 & 64) == 0) {
            this.enabled = true;
        } else {
            this.enabled = enabled;
        }
        if ((seen0 & 128) == 0) {
            this.idleOnly = false;
        } else {
            this.idleOnly = idleOnly;
        }
        if ((seen0 & 256) == 0) {
            this.lastConditionMet = null;
        } else {
            this.lastConditionMet = lastConditionMet;
        }
        if ((seen0 & 512) == 0) {
            this.reminderText = null;
        } else {
            this.reminderText = reminderText;
        }
        if ((seen0 & 1024) == 0) {
            this.calendarTime = null;
        } else {
            this.calendarTime = calendarTime;
        }
        if ((seen0 & 2048) == 0) {
            this.calendarZone = null;
        } else {
            this.calendarZone = calendarZone;
        }
        if ((seen0 & 4096) == 0) {
            this.calendarDays = CollectionsKt.emptyList();
        } else {
            this.calendarDays = calendarDays;
        }
        if ((seen0 & 8192) == 0) {
            this.notifyWhen = ConditionNotify.BecomesMet;
        } else {
            this.notifyWhen = notifyWhen;
        }
        if ((seen0 & 16384) == 0) {
            this.cooldownMs = null;
        } else {
            this.cooldownMs = cooldownMs;
        }
        if ((seen0 & 32768) == 0) {
            this.lastValue = null;
        } else {
            this.lastValue = lastValue;
        }
        if ((seen0 & 65536) == 0) {
            this.baselineValue = null;
        } else {
            this.baselineValue = baselineValue;
        }
        if ((seen0 & 131072) == 0) {
            this.baselineAtMs = null;
        } else {
            this.baselineAtMs = baselineAtMs;
        }
        if ((seen0 & 262144) == 0) {
            this.lastFiredAtMs = null;
        } else {
            this.lastFiredAtMs = lastFiredAtMs;
        }
        if (!((StringsKt.isBlank(this.id) || StringsKt.isBlank(this.threadId) || StringsKt.isBlank(this.goal)) ? false : true)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.nextAtMs >= 0 && (this.intervalMs == null || this.intervalMs.longValue() > 0))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.calendarTime != null) {
            if (this.intervalMs == null && this.calendarZone != null) {
                Iterable $this$all$iv = this.calendarDays;
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it = $this$all$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv = it.next();
                        Iterable $this$all$iv2 = $this$all$iv;
                        int it2 = ((Number) element$iv).intValue();
                        Iterator it3 = it;
                        if (((1 > it2 || it2 >= 8) ? 0 : 1) == 0) {
                            z2 = false;
                            break;
                        } else {
                            $this$all$iv = $this$all$iv2;
                            it = it3;
                        }
                    }
                } else {
                    z2 = true;
                }
                z = z2;
            }
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.cooldownMs == null || this.cooldownMs.longValue() > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(TriggerDefinition self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.threadId);
        output.encodeStringElement(serialDesc, 2, self.goal);
        output.encodeLongElement(serialDesc, 3, self.nextAtMs);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.intervalMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.intervalMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.conditionGoal != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.conditionGoal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.enabled) {
            output.encodeBooleanElement(serialDesc, 6, self.enabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.idleOnly) {
            output.encodeBooleanElement(serialDesc, 7, self.idleOnly);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.lastConditionMet != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.lastConditionMet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.reminderText != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.reminderText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.calendarTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.calendarTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.calendarZone != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.calendarZone);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.calendarDays, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, kSerializerArr[12], self.calendarDays);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.notifyWhen != ConditionNotify.BecomesMet) {
            output.encodeSerializableElement(serialDesc, 13, kSerializerArr[13], self.notifyWhen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.cooldownMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LongSerializer.INSTANCE, self.cooldownMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.lastValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.lastValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.baselineValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.baselineValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.baselineAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, LongSerializer.INSTANCE, self.baselineAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.lastFiredAtMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, LongSerializer.INSTANCE, self.lastFiredAtMs);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    public TriggerDefinition(String id, String threadId, String goal, long nextAtMs, Long intervalMs, String conditionGoal, boolean enabled, boolean idleOnly, Boolean lastConditionMet, String reminderText, String calendarTime, String calendarZone, List<Integer> calendarDays, ConditionNotify notifyWhen, Long cooldownMs, String lastValue, String baselineValue, Long baselineAtMs, Long lastFiredAtMs) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(calendarDays, "calendarDays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        this.id = id;
        this.threadId = threadId;
        this.goal = goal;
        this.nextAtMs = nextAtMs;
        this.intervalMs = intervalMs;
        this.conditionGoal = conditionGoal;
        this.enabled = enabled;
        this.idleOnly = idleOnly;
        this.lastConditionMet = lastConditionMet;
        this.reminderText = reminderText;
        this.calendarTime = calendarTime;
        this.calendarZone = calendarZone;
        this.calendarDays = calendarDays;
        this.notifyWhen = notifyWhen;
        this.cooldownMs = cooldownMs;
        this.lastValue = lastValue;
        this.baselineValue = baselineValue;
        this.baselineAtMs = baselineAtMs;
        this.lastFiredAtMs = lastFiredAtMs;
        if (!((StringsKt.isBlank(this.id) || StringsKt.isBlank(this.threadId) || StringsKt.isBlank(this.goal)) ? false : true)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.nextAtMs >= 0 && (this.intervalMs == null || this.intervalMs.longValue() > 0))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.calendarTime != null) {
            if (this.intervalMs == null && this.calendarZone != null) {
                Iterable $this$all$iv = this.calendarDays;
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it = $this$all$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        Object element$iv = it.next();
                        Iterator it2 = it;
                        int it3 = ((Number) element$iv).intValue();
                        Iterable $this$all$iv2 = $this$all$iv;
                        if (((1 > it3 || it3 >= 8) ? 0 : 1) == 0) {
                            z2 = false;
                            break;
                        } else {
                            it = it2;
                            $this$all$iv = $this$all$iv2;
                        }
                    }
                } else {
                    z2 = true;
                }
                z = z2 ? true : z;
            }
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(this.cooldownMs == null || this.cooldownMs.longValue() > 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ TriggerDefinition(String str, String str2, String str3, long j, Long l, String str4, boolean z, boolean z2, Boolean bool, String str5, String str6, String str7, List list, ConditionNotify conditionNotify, Long l2, String str8, String str9, Long l3, Long l4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? true : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? CollectionsKt.emptyList() : list, (i & 8192) != 0 ? ConditionNotify.BecomesMet : conditionNotify, (i & 16384) != 0 ? null : l2, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? null : str9, (131072 & i) != 0 ? null : l3, (i & 262144) != 0 ? null : l4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getThreadId() {
        return this.threadId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getNextAtMs() {
        return this.nextAtMs;
    }

    public final Long getIntervalMs() {
        return this.intervalMs;
    }

    public final String getConditionGoal() {
        return this.conditionGoal;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getIdleOnly() {
        return this.idleOnly;
    }

    public final Boolean getLastConditionMet() {
        return this.lastConditionMet;
    }

    public final String getReminderText() {
        return this.reminderText;
    }

    public final String getCalendarTime() {
        return this.calendarTime;
    }

    public final String getCalendarZone() {
        return this.calendarZone;
    }

    public final List<Integer> getCalendarDays() {
        return this.calendarDays;
    }

    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    public final Long getCooldownMs() {
        return this.cooldownMs;
    }

    public final String getLastValue() {
        return this.lastValue;
    }

    public final String getBaselineValue() {
        return this.baselineValue;
    }

    public final Long getBaselineAtMs() {
        return this.baselineAtMs;
    }

    public final Long getLastFiredAtMs() {
        return this.lastFiredAtMs;
    }
}
