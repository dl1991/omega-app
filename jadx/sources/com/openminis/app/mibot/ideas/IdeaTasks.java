package com.openminis.app.mibot.ideas;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTask;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdeaTasks.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bJ0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/mibot/ideas/IdeaTasks;", "", "<init>", "()V", "label", "", "text", "fireAt", "", "dayStartMs", "hour", "", "minute", "startOfDay", "ms", "defaultFire", MainScreenWatch.KEY_NOW, "oneShot", "Lcom/openminis/app/scheduled/ScheduledTask;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdeaTasks {
    public static final int $stable = 0;
    public static final IdeaTasks INSTANCE = new IdeaTasks();

    private IdeaTasks() {
    }

    public final String label(String text) {
        String strTake;
        Object element$iv;
        String string;
        String it;
        Intrinsics.checkNotNullParameter(text, "text");
        Iterator<String> it2 = StringsKt.lineSequence(StringsKt.trim((CharSequence) text).toString()).iterator();
        do {
            strTake = null;
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (String) element$iv;
        } while (StringsKt.isBlank(it));
        String str = (String) element$iv;
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            strTake = StringsKt.take(string, 40);
        }
        if (strTake == null) {
            strTake = "";
        }
        String str2 = strTake;
        if (str2.length() == 0) {
            str2 = "点子";
        }
        return str2;
    }

    public final long fireAt(long dayStartMs, int hour, int minute) {
        Calendar $this$fireAt_u24lambda_u242 = Calendar.getInstance();
        $this$fireAt_u24lambda_u242.setTimeInMillis(dayStartMs);
        $this$fireAt_u24lambda_u242.set(11, hour);
        $this$fireAt_u24lambda_u242.set(12, minute);
        $this$fireAt_u24lambda_u242.set(13, 0);
        $this$fireAt_u24lambda_u242.set(14, 0);
        return $this$fireAt_u24lambda_u242.getTimeInMillis();
    }

    public final long startOfDay(long ms) {
        Calendar $this$startOfDay_u24lambda_u243 = Calendar.getInstance();
        $this$startOfDay_u24lambda_u243.setTimeInMillis(ms);
        $this$startOfDay_u24lambda_u243.set(11, 0);
        $this$startOfDay_u24lambda_u243.set(12, 0);
        $this$startOfDay_u24lambda_u243.set(13, 0);
        $this$startOfDay_u24lambda_u243.set(14, 0);
        return $this$startOfDay_u24lambda_u243.getTimeInMillis();
    }

    public final long defaultFire(long now) {
        Calendar $this$defaultFire_u24lambda_u244 = Calendar.getInstance();
        $this$defaultFire_u24lambda_u244.setTimeInMillis(1800000 + now);
        if ($this$defaultFire_u24lambda_u244.get(12) != 0 || $this$defaultFire_u24lambda_u244.get(13) != 0 || $this$defaultFire_u24lambda_u244.get(14) != 0) {
            $this$defaultFire_u24lambda_u244.add(11, 1);
        }
        $this$defaultFire_u24lambda_u244.set(12, 0);
        $this$defaultFire_u24lambda_u244.set(13, 0);
        $this$defaultFire_u24lambda_u244.set(14, 0);
        return $this$defaultFire_u24lambda_u244.getTimeInMillis();
    }

    public static /* synthetic */ ScheduledTask oneShot$default(IdeaTasks ideaTasks, String str, long j, int i, int i2, String str2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            str2 = ideaTasks.label(str);
        }
        return ideaTasks.oneShot(str, j, i, i2, str2);
    }

    public final ScheduledTask oneShot(String text, long dayStartMs, int hour, int minute, String label) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(label, "label");
        String string = StringsKt.trim((CharSequence) label).toString();
        if (string.length() == 0) {
            string = INSTANCE.label(text);
        }
        return new ScheduledTask(null, StringsKt.take(string, 60), RangesKt.coerceIn(hour, 0, 23), RangesKt.coerceIn(minute, 0, 59), ScheduledRepeatMode.ONCE, null, StringsKt.trim((CharSequence) text).toString(), null, null, null, null, null, false, 0L, Long.valueOf(startOfDay(dayStartMs)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073725345, null);
    }
}
