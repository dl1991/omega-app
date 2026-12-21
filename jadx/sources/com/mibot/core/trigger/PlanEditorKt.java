package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlanEditor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003\u001a\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\n\u001a\n\u0010\u000b\u001a\u00020\b*\u00020\f\u001a0\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"EDIT_TIME", "Ljava/time/format/DateTimeFormatter;", "formatPlanEditorTime", "", "atMs", "", "zone", "newPlanDraft", "Lcom/mibot/core/trigger/PlanDraft;", "nowMs", "Ljava/time/ZoneId;", "toPlanDraft", "Lcom/mibot/core/trigger/TriggerDefinition;", "editedTrigger", "draft", "original", "newId", "newThreadId", "invalid", "", HelperHandoff.KEY_REASON, "Lcom/mibot/core/trigger/PlanValidation;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PlanEditorKt {
    private static final DateTimeFormatter EDIT_TIME;

    /* JADX INFO: compiled from: PlanEditor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlanRepeat.values().length];
            try {
                iArr[PlanRepeat.Once.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[PlanRepeat.Interval.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[PlanRepeat.Daily.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[PlanRepeat.Weekly.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        DateTimeFormatter dateTimeFormatterWithResolverStyle = DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(ResolverStyle.STRICT);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterWithResolverStyle, "withResolverStyle(...)");
        EDIT_TIME = dateTimeFormatterWithResolverStyle;
    }

    public static final String formatPlanEditorTime(long atMs, String zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        String str = EDIT_TIME.format(Instant.ofEpochMilli(atMs).atZone(ZoneId.of(zone)));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ PlanDraft newPlanDraft$default(long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return newPlanDraft(j, zoneId);
    }

    public static final PlanDraft newPlanDraft(long nowMs, ZoneId zone) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        ZonedDateTime first = Instant.ofEpochMilli(nowMs).atZone(zone).plusHours(1L).withSecond(0).withNano(0);
        String str = EDIT_TIME.format(first);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String id = zone.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return new PlanDraft("", false, null, null, str, null, null, id, SetsKt.setOf(Integer.valueOf(first.getDayOfWeek().getValue())), false, false, null, null, 7790, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    public static final PlanDraft toPlanDraft(TriggerDefinition $this$toPlanDraft) {
        PlanRepeat planRepeat;
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter($this$toPlanDraft, "<this>");
        String zone = $this$toPlanDraft.getCalendarZone();
        if (zone == null) {
            zone = ZoneId.systemDefault().getId();
        }
        String reminderText = $this$toPlanDraft.getReminderText();
        if (reminderText == null) {
            reminderText = $this$toPlanDraft.getGoal();
        }
        String str = reminderText;
        boolean z = $this$toPlanDraft.getReminderText() != null;
        String conditionGoal = $this$toPlanDraft.getConditionGoal();
        String str2 = conditionGoal == null ? "" : conditionGoal;
        if ($this$toPlanDraft.getCalendarTime() != null && $this$toPlanDraft.getCalendarDays().isEmpty()) {
            planRepeat = PlanRepeat.Daily;
        } else if ($this$toPlanDraft.getCalendarTime() != null) {
            planRepeat = PlanRepeat.Weekly;
        } else {
            planRepeat = $this$toPlanDraft.getIntervalMs() != null ? PlanRepeat.Interval : PlanRepeat.Once;
        }
        long nextAtMs = $this$toPlanDraft.getNextAtMs();
        Intrinsics.checkNotNull(zone);
        String planEditorTime = formatPlanEditorTime(nextAtMs, zone);
        Long intervalMs = $this$toPlanDraft.getIntervalMs();
        if (intervalMs != null) {
            long it = intervalMs.longValue();
            strValueOf = String.valueOf(it / ((long) 60000));
            if (strValueOf == null) {
                strValueOf = "60";
            }
        } else {
            strValueOf = "60";
        }
        String str3 = strValueOf;
        String calendarTime = $this$toPlanDraft.getCalendarTime();
        if (calendarTime == null) {
            calendarTime = "09:00";
        }
        String str4 = calendarTime;
        Set set = CollectionsKt.toSet($this$toPlanDraft.getCalendarDays());
        boolean idleOnly = $this$toPlanDraft.getIdleOnly();
        boolean enabled = $this$toPlanDraft.getEnabled();
        ConditionNotify notifyWhen = $this$toPlanDraft.getNotifyWhen();
        Long cooldownMs = $this$toPlanDraft.getCooldownMs();
        if (cooldownMs != null) {
            long it2 = cooldownMs.longValue();
            strValueOf2 = String.valueOf(it2 / ((long) 60000));
        } else {
            strValueOf2 = null;
        }
        if (strValueOf2 == null) {
            strValueOf2 = "";
        }
        return new PlanDraft(str, z, str2, planRepeat, planEditorTime, str3, str4, zone, set, idleOnly, enabled, notifyWhen, strValueOf2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0124, code lost:
    
        if (r17 == false) goto L125;
     */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.time.ZonedDateTime] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TriggerDefinition editedTrigger(PlanDraft draft, TriggerDefinition original, String newId, String newThreadId, long nowMs) {
        long nextAt;
        Long intervalMs;
        String calendarTime;
        String calendarZone;
        List calendarDays;
        Long cooldownMs;
        boolean z;
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(newThreadId, "newThreadId");
        String content = StringsKt.trim((CharSequence) draft.getContent()).toString();
        if (content.length() == 0) {
            invalid(PlanValidation.MissingContent);
            throw new KotlinNothingValueException();
        }
        if (content.length() > (draft.getReminder() ? 2000 : 4000)) {
            invalid(PlanValidation.ContentTooLong);
            throw new KotlinNothingValueException();
        }
        String string = StringsKt.trim((CharSequence) draft.getCondition()).toString();
        if (string.length() == 0) {
            string = null;
        }
        String condition = string;
        if ((condition != null ? condition.length() : 0) > 2000) {
            invalid(PlanValidation.ConditionTooLong);
            throw new KotlinNothingValueException();
        }
        if (draft.getReminder() && condition != null) {
            invalid(PlanValidation.ReminderWithCondition);
            throw new KotlinNothingValueException();
        }
        try {
            ZoneId zone = ZoneId.of(StringsKt.trim((CharSequence) draft.getZone()).toString());
            List calendarDays2 = CollectionsKt.emptyList();
            switch (WhenMappings.$EnumSwitchMapping$0[draft.getRepeat().ordinal()]) {
                case 1:
                case 2:
                    try {
                        long nextAt2 = LocalDateTime.parse(StringsKt.trim((CharSequence) draft.getFirstAt()).toString(), EDIT_TIME).atZone(zone).toInstant().toEpochMilli();
                        if (nextAt2 <= nowMs) {
                            invalid(PlanValidation.TimeNotFuture);
                            throw new KotlinNothingValueException();
                        }
                        if (draft.getRepeat() != PlanRepeat.Interval) {
                            nextAt = nextAt2;
                            intervalMs = null;
                            calendarTime = null;
                            calendarZone = null;
                            calendarDays = calendarDays2;
                        } else {
                            Long minutes = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) draft.getIntervalMinutes()).toString());
                            if (minutes != null) {
                                if (RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(1, 525600), minutes.longValue())) {
                                    Long intervalMs2 = Long.valueOf(minutes.longValue() * ((long) 60000));
                                    nextAt = nextAt2;
                                    intervalMs = intervalMs2;
                                    calendarTime = null;
                                    calendarZone = null;
                                    calendarDays = calendarDays2;
                                }
                                break;
                            }
                            invalid(PlanValidation.InvalidInterval);
                            throw new KotlinNothingValueException();
                        }
                    } catch (Exception e) {
                        invalid(PlanValidation.InvalidFirstTime);
                        throw new KotlinNothingValueException();
                    }
                    break;
                case 3:
                case 4:
                    List days = draft.getRepeat() == PlanRepeat.Weekly ? CollectionsKt.sorted(draft.getWeekdays()) : CollectionsKt.emptyList();
                    if (draft.getRepeat() == PlanRepeat.Weekly) {
                        if (!days.isEmpty()) {
                            List $this$any$iv = days;
                            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = $this$any$iv.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z = false;
                                    } else {
                                        Object element$iv = it.next();
                                        Iterable $this$any$iv2 = $this$any$iv;
                                        int it2 = ((Number) element$iv).intValue();
                                        if (!(1 <= it2 && it2 < 8)) {
                                            z = true;
                                        } else {
                                            $this$any$iv = $this$any$iv2;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        invalid(PlanValidation.InvalidWeekdays);
                        throw new KotlinNothingValueException();
                    }
                    try {
                        String string2 = StringsKt.trim((CharSequence) draft.getClock()).toString();
                        String id = zone.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        long nextAt3 = TriggersKt.nextCalendarAt(string2, id, days, nowMs);
                        String calendarTime2 = StringsKt.trim((CharSequence) draft.getClock()).toString();
                        String calendarZone2 = zone.getId();
                        nextAt = nextAt3;
                        intervalMs = null;
                        calendarTime = calendarTime2;
                        calendarZone = calendarZone2;
                        calendarDays = days;
                    } catch (Exception e2) {
                        invalid(PlanValidation.InvalidClock);
                        throw new KotlinNothingValueException();
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (condition != null && !StringsKt.isBlank(draft.getCooldownMinutes())) {
                Long minutes2 = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) draft.getCooldownMinutes()).toString());
                if (minutes2 != null) {
                    if (RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(1, 525600), minutes2.longValue())) {
                        cooldownMs = Long.valueOf(minutes2.longValue() * ((long) 60000));
                    }
                }
                invalid(PlanValidation.InvalidCooldown);
                throw new KotlinNothingValueException();
            }
            cooldownMs = null;
            String reminderText = draft.getReminder() ? content : null;
            TriggerDefinition base = original == null ? new TriggerDefinition(newId, newThreadId, content, nextAt, (Long) null, (String) null, false, false, (Boolean) null, (String) null, (String) null, (String) null, (List) null, (ConditionNotify) null, (Long) null, (String) null, (String) null, (Long) null, (Long) null, 524272, (DefaultConstructorMarker) null) : original;
            TriggerDefinition updated = base.copy((327679 & 1) != 0 ? base.id : null, (327679 & 2) != 0 ? base.threadId : null, (327679 & 4) != 0 ? base.goal : content, (327679 & 8) != 0 ? base.nextAtMs : nextAt, (327679 & 16) != 0 ? base.intervalMs : intervalMs, (327679 & 32) != 0 ? base.conditionGoal : condition, (327679 & 64) != 0 ? base.enabled : draft.getEnabled(), (327679 & 128) != 0 ? base.idleOnly : draft.getWhenIdle(), (327679 & 256) != 0 ? base.lastConditionMet : null, (327679 & 512) != 0 ? base.reminderText : reminderText, (327679 & 1024) != 0 ? base.calendarTime : calendarTime, (327679 & 2048) != 0 ? base.calendarZone : calendarZone, (327679 & 4096) != 0 ? base.calendarDays : calendarDays, (327679 & 8192) != 0 ? base.notifyWhen : draft.getNotifyWhen(), (327679 & 16384) != 0 ? base.cooldownMs : cooldownMs, (327679 & 32768) != 0 ? base.lastValue : null, (327679 & 65536) != 0 ? base.baselineValue : null, (327679 & 131072) != 0 ? base.baselineAtMs : null, (327679 & 262144) != 0 ? base.lastFiredAtMs : null);
            return original == null ? updated : ConditionCheckKt.withConditionHistoryFrom(updated, original);
        } catch (Exception e3) {
            invalid(PlanValidation.InvalidZone);
            throw new KotlinNothingValueException();
        }
    }

    private static final Void invalid(PlanValidation reason) {
        throw new PlanValidationException(reason);
    }
}
