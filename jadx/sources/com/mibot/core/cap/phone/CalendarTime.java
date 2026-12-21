package com.mibot.core.cap.phone;

import com.mibot.core.observation.ObservationKt;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/cap/phone/CalendarTime;", "", "<init>", "()V", "parse", "", "s", "", "allDay", "", "zone", "Ljava/time/ZoneId;", "utcAllDay", "(Ljava/lang/String;ZLjava/time/ZoneId;Z)Ljava/lang/Long;", "defaultEnd", "begin", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarTime {
    public static final CalendarTime INSTANCE = new CalendarTime();

    private CalendarTime() {
    }

    public static /* synthetic */ Long parse$default(CalendarTime calendarTime, String str, boolean z, ZoneId zoneId, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return calendarTime.parse(str, z, zoneId, z2);
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.time.ZonedDateTime] */
    public final Long parse(String s, boolean allDay, ZoneId zone, boolean utcAllDay) {
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(zone, "zone");
        String t = StringsKt.trim((CharSequence) s).toString();
        try {
            Result.Companion companion = Result.INSTANCE;
            CalendarTime calendarTime = this;
            return Long.valueOf(OffsetDateTime.parse(t).toInstant().toEpochMilli());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
            try {
                Result.Companion companion3 = Result.INSTANCE;
                return Long.valueOf(LocalDateTime.parse(t).atZone(zone).toInstant().toEpochMilli());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    return Long.valueOf(LocalDateTime.parse(t + ":00").atZone(zone).toInstant().toEpochMilli());
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    if (allDay) {
                        try {
                            Result.Companion companion7 = Result.INSTANCE;
                            return Long.valueOf(LocalDate.parse(t).atStartOfDay(utcAllDay ? ZoneOffset.UTC : zone).toInstant().toEpochMilli());
                        } catch (Throwable th4) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            return null;
                        }
                    }
                    return null;
                }
            }
        }
    }

    public final long defaultEnd(long begin, boolean allDay) {
        return (allDay ? 86400000L : 3600000L) + begin;
    }
}
