package com.mibot.task;

import android.app.ActivityManager;
import android.content.Context;
import com.mibot.i18n.UiTextKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ParallelCapability.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/task/ParallelCapability;", "", "<init>", "()V", "MIN_SDK", "", "DEFAULT_MAX", "MAX", "LOW_RAM_AVAIL_BYTES", "", "SECOND_DISPLAY_FAILED", "", "getSECOND_DISPLAY_FAILED", "()Ljava/lang/String;", "detect", "Lcom/mibot/task/ParallelLimit;", "sdk", "lowRam", "", "userMax", "secondDisplayFailed", "isLowRamDevice", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ParallelCapability {
    public static final int $stable = 0;
    public static final int DEFAULT_MAX = 2;
    public static final ParallelCapability INSTANCE = new ParallelCapability();
    private static final long LOW_RAM_AVAIL_BYTES = 174063616;
    private static final int MAX = 3;
    public static final int MIN_SDK = 34;

    private ParallelCapability() {
    }

    public final String getSECOND_DISPLAY_FAILED() {
        return UiTextKt.tr(R.string.parallel_second_display_failed, new Object[0]);
    }

    public final ParallelLimit detect(int sdk, boolean lowRam, int userMax, boolean secondDisplayFailed) {
        if (sdk < 34) {
            return new ParallelLimit(1, UiTextKt.tr(R.string.parallel_needs_14, new Object[0]));
        }
        if (lowRam) {
            return new ParallelLimit(1, UiTextKt.tr(R.string.parallel_low_ram, new Object[0]));
        }
        return secondDisplayFailed ? new ParallelLimit(1, getSECOND_DISPLAY_FAILED()) : new ParallelLimit(RangesKt.coerceIn(userMax, 1, 3), null);
    }

    public final boolean isLowRamDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityManager am = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (am == null) {
            return false;
        }
        if (am.isLowRamDevice()) {
            return true;
        }
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        am.getMemoryInfo(mi);
        return mi.availMem <= LOW_RAM_AVAIL_BYTES;
    }
}
