package com.openminis.app.service;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicIslandSupport.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/service/DynamicIslandSupport;", "", "<init>", "()V", "TAG", "", "capableCache", "", "Ljava/lang/Boolean;", "capableCachedAtMs", "", "CAPABILITY_TTL_MS", "invalidateCapabilityCache", "", "cacheCapability", "capable", "isDynamicIslandCapable", "context", "Landroid/content/Context;", "isDynamicIslandActive", "userEnabled", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DynamicIslandSupport {
    private static final long CAPABILITY_TTL_MS = 5000;
    private static final String TAG = "DynamicIslandSupport";
    private static volatile Boolean capableCache;
    private static volatile long capableCachedAtMs;
    public static final DynamicIslandSupport INSTANCE = new DynamicIslandSupport();
    public static final int $stable = 8;

    private DynamicIslandSupport() {
    }

    public final void invalidateCapabilityCache() {
        capableCache = null;
    }

    private final boolean cacheCapability(boolean capable) {
        capableCachedAtMs = SystemClock.elapsedRealtime();
        capableCache = Boolean.valueOf(capable);
        return capable;
    }

    public final boolean isDynamicIslandCapable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 36) {
            return false;
        }
        Boolean bool = capableCache;
        boolean z = true;
        if (bool != null) {
            boolean cached = bool.booleanValue();
            long age = SystemClock.elapsedRealtime() - capableCachedAtMs;
            if (0 <= age && age < 5000) {
                return cached;
            }
        }
        try {
            NotificationManager nm = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (nm == null || !nm.canPostPromotedNotifications()) {
                z = false;
            }
            return cacheCapability(z);
        } catch (Throwable t) {
            Log.w(TAG, "canPostPromotedNotifications() failed: " + t.getMessage());
            return cacheCapability(false);
        }
    }

    public final boolean isDynamicIslandActive(Context context, boolean userEnabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        return userEnabled && isDynamicIslandCapable(context);
    }
}
