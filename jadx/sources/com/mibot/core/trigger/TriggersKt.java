package com.mibot.core.trigger;

import com.mibot.core.observation.ObservationKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u001a,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\r\u001a\u00020\u0007\u001a\u0012\u0010\u0010\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007\u001a$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\f\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"slotTaken", "", "Lcom/mibot/core/trigger/TriggerDefinition;", "windows", "", "Lcom/mibot/core/trigger/TriggerWindow;", "nextCalendarAt", "", "time", "", "zone", "days", "", "afterMs", "CALENDAR_CLOCK", "Ljava/time/format/DateTimeFormatter;", "rescheduledTo", "nextAtMs", "upcoming", "def", "count", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TriggersKt {
    private static final DateTimeFormatter CALENDAR_CLOCK;

    public static final boolean slotTaken(TriggerDefinition $this$slotTaken, List<TriggerWindow> windows) {
        Intrinsics.checkNotNullParameter($this$slotTaken, "<this>");
        Intrinsics.checkNotNullParameter(windows, "windows");
        List<TriggerWindow> $this$any$iv = windows;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            TriggerWindow it = (TriggerWindow) element$iv;
            if (Intrinsics.areEqual(it.getTriggerId(), $this$slotTaken.getId()) && it.getDueAtMs() == $this$slotTaken.getNextAtMs()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.time.ZonedDateTime] */
    public static final long nextCalendarAt(String time, String zone, List<Integer> days, long afterMs) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(days, "days");
        LocalTime localTime = LocalTime.parse(time);
        ZoneId zoneId = ZoneId.of(zone);
        LocalDate localDate = Instant.ofEpochMilli(afterMs).atZone(zoneId).toLocalDate();
        for (int i = 0; i < 9; i++) {
            long candidate = localDate.atTime(localTime).atZone(zoneId).toInstant().toEpochMilli();
            if (candidate > afterMs && (days.isEmpty() || days.contains(Integer.valueOf(localDate.getDayOfWeek().getValue())))) {
                return candidate;
            }
            localDate = localDate.plusDays(1L);
        }
        throw new IllegalStateException("calendar schedule has no matching day".toString());
    }

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("HH:mm");
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        CALENDAR_CLOCK = dateTimeFormatterOfPattern;
    }

    public static final TriggerDefinition rescheduledTo(TriggerDefinition $this$rescheduledTo, long nextAtMs) {
        Intrinsics.checkNotNullParameter($this$rescheduledTo, "<this>");
        String zone = $this$rescheduledTo.getCalendarZone();
        return $this$rescheduledTo.copy((327679 & 1) != 0 ? $this$rescheduledTo.id : null, (327679 & 2) != 0 ? $this$rescheduledTo.threadId : null, (327679 & 4) != 0 ? $this$rescheduledTo.goal : null, (327679 & 8) != 0 ? $this$rescheduledTo.nextAtMs : nextAtMs, (327679 & 16) != 0 ? $this$rescheduledTo.intervalMs : null, (327679 & 32) != 0 ? $this$rescheduledTo.conditionGoal : null, (327679 & 64) != 0 ? $this$rescheduledTo.enabled : true, (327679 & 128) != 0 ? $this$rescheduledTo.idleOnly : false, (327679 & 256) != 0 ? $this$rescheduledTo.lastConditionMet : null, (327679 & 512) != 0 ? $this$rescheduledTo.reminderText : null, (327679 & 1024) != 0 ? $this$rescheduledTo.calendarTime : $this$rescheduledTo.getCalendarTime() != null ? zone != null ? CALENDAR_CLOCK.format(Instant.ofEpochMilli(nextAtMs).atZone(ZoneId.of(zone))) : null : null, (327679 & 2048) != 0 ? $this$rescheduledTo.calendarZone : null, (327679 & 4096) != 0 ? $this$rescheduledTo.calendarDays : null, (327679 & 8192) != 0 ? $this$rescheduledTo.notifyWhen : null, (327679 & 16384) != 0 ? $this$rescheduledTo.cooldownMs : null, (327679 & 32768) != 0 ? $this$rescheduledTo.lastValue : null, (327679 & 65536) != 0 ? $this$rescheduledTo.baselineValue : null, (327679 & 131072) != 0 ? $this$rescheduledTo.baselineAtMs : null, (327679 & 262144) != 0 ? $this$rescheduledTo.lastFiredAtMs : null);
    }

    public static final List<Long> upcoming(TriggerDefinition def, long afterMs, int count) {
        long jNextCalendarAt;
        Intrinsics.checkNotNullParameter(def, "def");
        if (count <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList(count);
        int i = 0;
        if (def.getCalendarTime() != null) {
            if (def.getNextAtMs() >= afterMs) {
                jNextCalendarAt = def.getNextAtMs();
            } else {
                String calendarTime = def.getCalendarTime();
                String calendarZone = def.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone);
                jNextCalendarAt = nextCalendarAt(calendarTime, calendarZone, def.getCalendarDays(), afterMs);
            }
            long at = jNextCalendarAt;
            while (i < count) {
                out.add(Long.valueOf(at));
                String calendarTime2 = def.getCalendarTime();
                String calendarZone2 = def.getCalendarZone();
                Intrinsics.checkNotNull(calendarZone2);
                at = nextCalendarAt(calendarTime2, calendarZone2, def.getCalendarDays(), at);
                i++;
            }
        } else if (def.getIntervalMs() == null || def.getIntervalMs().longValue() <= 0) {
            out.add(Long.valueOf(def.getNextAtMs()));
        } else {
            long t = def.getNextAtMs();
            if (t < afterMs) {
                t += (((afterMs - t) / def.getIntervalMs().longValue()) * def.getIntervalMs().longValue()) + def.getIntervalMs().longValue();
            }
            while (i < count) {
                out.add(Long.valueOf(t));
                t += def.getIntervalMs().longValue();
                i++;
            }
        }
        return out;
    }
}
