package com.mibot.core.trigger;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlanEditor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0091\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001J\u0013\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u000fHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018¨\u0006;"}, d2 = {"Lcom/mibot/core/trigger/PlanDraft;", "", "content", "", NotificationCompat.CATEGORY_REMINDER, "", "condition", "repeat", "Lcom/mibot/core/trigger/PlanRepeat;", "firstAt", "intervalMinutes", "clock", "zone", "weekdays", "", "", "whenIdle", "enabled", "notifyWhen", "Lcom/mibot/core/trigger/ConditionNotify;", "cooldownMinutes", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/mibot/core/trigger/PlanRepeat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;ZZLcom/mibot/core/trigger/ConditionNotify;Ljava/lang/String;)V", "getContent", "()Ljava/lang/String;", "getReminder", "()Z", "getCondition", "getRepeat", "()Lcom/mibot/core/trigger/PlanRepeat;", "getFirstAt", "getIntervalMinutes", "getClock", "getZone", "getWeekdays", "()Ljava/util/Set;", "getWhenIdle", "getEnabled", "getNotifyWhen", "()Lcom/mibot/core/trigger/ConditionNotify;", "getCooldownMinutes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PlanDraft {
    private final String clock;
    private final String condition;
    private final String content;
    private final String cooldownMinutes;
    private final boolean enabled;
    private final String firstAt;
    private final String intervalMinutes;
    private final ConditionNotify notifyWhen;
    private final boolean reminder;
    private final PlanRepeat repeat;
    private final Set<Integer> weekdays;
    private final boolean whenIdle;
    private final String zone;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getWhenIdle() {
        return this.whenIdle;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCooldownMinutes() {
        return this.cooldownMinutes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getReminder() {
        return this.reminder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlanRepeat getRepeat() {
        return this.repeat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstAt() {
        return this.firstAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIntervalMinutes() {
        return this.intervalMinutes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClock() {
        return this.clock;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    public final Set<Integer> component9() {
        return this.weekdays;
    }

    public final PlanDraft copy(String content, boolean reminder, String condition, PlanRepeat repeat, String firstAt, String intervalMinutes, String clock, String zone, Set<Integer> weekdays, boolean whenIdle, boolean enabled, ConditionNotify notifyWhen, String cooldownMinutes) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(firstAt, "firstAt");
        Intrinsics.checkNotNullParameter(intervalMinutes, "intervalMinutes");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(cooldownMinutes, "cooldownMinutes");
        return new PlanDraft(content, reminder, condition, repeat, firstAt, intervalMinutes, clock, zone, weekdays, whenIdle, enabled, notifyWhen, cooldownMinutes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanDraft)) {
            return false;
        }
        PlanDraft planDraft = (PlanDraft) other;
        return Intrinsics.areEqual(this.content, planDraft.content) && this.reminder == planDraft.reminder && Intrinsics.areEqual(this.condition, planDraft.condition) && this.repeat == planDraft.repeat && Intrinsics.areEqual(this.firstAt, planDraft.firstAt) && Intrinsics.areEqual(this.intervalMinutes, planDraft.intervalMinutes) && Intrinsics.areEqual(this.clock, planDraft.clock) && Intrinsics.areEqual(this.zone, planDraft.zone) && Intrinsics.areEqual(this.weekdays, planDraft.weekdays) && this.whenIdle == planDraft.whenIdle && this.enabled == planDraft.enabled && this.notifyWhen == planDraft.notifyWhen && Intrinsics.areEqual(this.cooldownMinutes, planDraft.cooldownMinutes);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.content.hashCode() * 31) + Boolean.hashCode(this.reminder)) * 31) + this.condition.hashCode()) * 31) + this.repeat.hashCode()) * 31) + this.firstAt.hashCode()) * 31) + this.intervalMinutes.hashCode()) * 31) + this.clock.hashCode()) * 31) + this.zone.hashCode()) * 31) + this.weekdays.hashCode()) * 31) + Boolean.hashCode(this.whenIdle)) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.notifyWhen.hashCode()) * 31) + this.cooldownMinutes.hashCode();
    }

    public String toString() {
        return "PlanDraft(content=" + this.content + ", reminder=" + this.reminder + ", condition=" + this.condition + ", repeat=" + this.repeat + ", firstAt=" + this.firstAt + ", intervalMinutes=" + this.intervalMinutes + ", clock=" + this.clock + ", zone=" + this.zone + ", weekdays=" + this.weekdays + ", whenIdle=" + this.whenIdle + ", enabled=" + this.enabled + ", notifyWhen=" + this.notifyWhen + ", cooldownMinutes=" + this.cooldownMinutes + ")";
    }

    public PlanDraft(String content, boolean reminder, String condition, PlanRepeat repeat, String firstAt, String intervalMinutes, String clock, String zone, Set<Integer> weekdays, boolean whenIdle, boolean enabled, ConditionNotify notifyWhen, String cooldownMinutes) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Intrinsics.checkNotNullParameter(firstAt, "firstAt");
        Intrinsics.checkNotNullParameter(intervalMinutes, "intervalMinutes");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(weekdays, "weekdays");
        Intrinsics.checkNotNullParameter(notifyWhen, "notifyWhen");
        Intrinsics.checkNotNullParameter(cooldownMinutes, "cooldownMinutes");
        this.content = content;
        this.reminder = reminder;
        this.condition = condition;
        this.repeat = repeat;
        this.firstAt = firstAt;
        this.intervalMinutes = intervalMinutes;
        this.clock = clock;
        this.zone = zone;
        this.weekdays = weekdays;
        this.whenIdle = whenIdle;
        this.enabled = enabled;
        this.notifyWhen = notifyWhen;
        this.cooldownMinutes = cooldownMinutes;
    }

    public /* synthetic */ PlanDraft(String str, boolean z, String str2, PlanRepeat planRepeat, String str3, String str4, String str5, String str6, Set set, boolean z2, boolean z3, ConditionNotify conditionNotify, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? PlanRepeat.Once : planRepeat, str3, (i & 32) != 0 ? "60" : str4, (i & 64) != 0 ? "09:00" : str5, str6, (i & 256) != 0 ? SetsKt.emptySet() : set, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? true : z3, (i & 2048) != 0 ? ConditionNotify.BecomesMet : conditionNotify, (i & 4096) != 0 ? "" : str7);
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getReminder() {
        return this.reminder;
    }

    public final String getCondition() {
        return this.condition;
    }

    public final PlanRepeat getRepeat() {
        return this.repeat;
    }

    public final String getFirstAt() {
        return this.firstAt;
    }

    public final String getIntervalMinutes() {
        return this.intervalMinutes;
    }

    public final String getClock() {
        return this.clock;
    }

    public final String getZone() {
        return this.zone;
    }

    public final Set<Integer> getWeekdays() {
        return this.weekdays;
    }

    public final boolean getWhenIdle() {
        return this.whenIdle;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final ConditionNotify getNotifyWhen() {
        return this.notifyWhen;
    }

    public final String getCooldownMinutes() {
        return this.cooldownMinutes;
    }
}
