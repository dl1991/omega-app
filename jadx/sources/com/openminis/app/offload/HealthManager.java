package com.openminis.app.offload;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HealthManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/offload/HealthManager;", "", "<init>", "()V", "isAvailable", "", NotificationCompat.CATEGORY_STATUS, "", "context", "Landroid/content/Context;", "readSteps", "startMs", "", "endMs", "readHeartRate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HealthManager {
    public static final int $stable = 0;
    public static final HealthManager INSTANCE = new HealthManager();

    private HealthManager() {
    }

    public final boolean isAvailable() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public final String status(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isAvailable()) {
            return "Health Connect requires Android 14 or later. Current: API " + Build.VERSION.SDK_INT;
        }
        return "Health Connect available. Use the Health Connect app to grant permissions.";
    }

    public final String readSteps(Context context, long startMs, long endMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !isAvailable() ? "Error: Health Connect not available" : "Health Connect integration pending. Add 'androidx.health.connect:connect-client' dependency and implement HealthConnectClient usage.";
    }

    public final String readHeartRate(Context context, long startMs, long endMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !isAvailable() ? "Error: Health Connect not available" : "Health Connect integration pending.";
    }
}
