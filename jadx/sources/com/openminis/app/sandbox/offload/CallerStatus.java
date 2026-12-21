package com.openminis.app.sandbox.offload;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.UStringsKt;

/* JADX INFO: compiled from: SpeechSystem.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/CallerStatus;", "", "<init>", "()V", "STOP_SIGNALS", "", "alive", "", NotificationCompat.CATEGORY_STATUS, "", "mask", "field", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallerStatus {
    public static final int $stable = 0;
    public static final CallerStatus INSTANCE = new CallerStatus();
    private static final long STOP_SIGNALS = 16643;

    private CallerStatus() {
    }

    public final boolean alive(String status) {
        List<String> groupValues;
        if (status == null) {
            return false;
        }
        String str = null;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^State:\\s*(\\S)", RegexOption.MULTILINE), status, 0, 2, null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null) {
            str = groupValues.get(1);
        }
        String state = str;
        return (Intrinsics.areEqual(state, "Z") || Intrinsics.areEqual(state, "X") || ((mask(status, "SigPnd") | mask(status, "ShdPnd")) & STOP_SIGNALS) != 0) ? false : true;
    }

    private final long mask(String status, String field) {
        List<String> groupValues;
        String str;
        ULong uLongOrNull;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^" + field + ":\\s*([0-9a-fA-F]+)", RegexOption.MULTILINE), status, 0, 2, null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = groupValues.get(1)) == null || (uLongOrNull = UStringsKt.toULongOrNull(str, 16)) == null) {
            return 0L;
        }
        return uLongOrNull.getData();
    }
}
