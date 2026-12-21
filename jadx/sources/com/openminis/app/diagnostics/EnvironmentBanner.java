package com.openminis.app.diagnostics;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvironmentBanner.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/openminis/app/diagnostics/EnvironmentBanner;", "", "<init>", "()V", "TAG", "", "log", "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvironmentBanner {
    public static final int $stable = 0;
    public static final EnvironmentBanner INSTANCE = new EnvironmentBanner();
    private static final String TAG = "Env";

    private EnvironmentBanner() {
    }

    public final void log(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Runtime rt = Runtime.getRuntime();
            Object systemService = context.getSystemService(MainScreenWatch.KEY_ACTIVITY);
            ActivityManager am = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            ActivityManager.MemoryInfo it = new ActivityManager.MemoryInfo();
            if (am != null) {
                am.getMemoryInfo(it);
            }
            int memClass = am != null ? am.getMemoryClass() : -1;
            int largeMemClass = am != null ? am.getLargeMemoryClass() : -1;
            AppLogger appLogger = AppLogger.INSTANCE;
            String str = Build.MANUFACTURER;
            String str2 = Build.BRAND;
            String str3 = Build.MODEL;
            String str4 = Build.DEVICE;
            String str5 = Build.PRODUCT;
            String str6 = Build.VERSION.RELEASE;
            int i = Build.VERSION.SDK_INT;
            int largeMemClass2 = largeMemClass;
            String str7 = Build.DISPLAY;
            int memClass2 = memClass;
            String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
            appLogger.info(TAG, "[Env] device=" + str + "/" + str2 + "/" + str3 + " device_codename=" + str4 + " product=" + str5 + " android=" + str6 + " sdk=" + i + " rom=" + str7 + " abi=" + ArraysKt.joinToString$default(SUPPORTED_ABIS, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            AppLogger.INSTANCE.info(TAG, "[Env] heapCeilingMB=" + (rt.maxMemory() / 1048576) + " memoryClassMB=" + memClass2 + " largeMemoryClassMB=" + largeMemClass2 + " deviceTotalRamMB=" + (it.totalMem / 1048576) + " deviceAvailRamMB=" + (it.availMem / 1048576) + " lowMemThresholdMB=" + (it.threshold / 1048576) + " deviceLowMemory=" + it.lowMemory + " cpuCores=" + rt.availableProcessors());
            AppLogger.INSTANCE.info(TAG, "[Env] memory " + MemorySnapshot.INSTANCE.capture().toLogString());
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "[Env] banner failed: " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }
}
