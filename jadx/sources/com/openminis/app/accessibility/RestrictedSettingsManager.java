package com.openminis.app.accessibility;

import android.content.Context;
import android.os.Build;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.ShizukuManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RestrictedSettingsManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0016\u0010\u000f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/accessibility/RestrictedSettingsManager;", "", "<init>", "()V", "TAG", "", "cleared", "", "isRestricted", "context", "Landroid/content/Context;", "isRestrictedSource", "packageSource", "", "isRestrictedSource$app_githubDebug", "clearWithShizuku", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestrictedSettingsManager {
    private static final String TAG = "RestrictedSettings";
    private static volatile boolean cleared;
    public static final RestrictedSettingsManager INSTANCE = new RestrictedSettingsManager();
    public static final int $stable = 8;

    private RestrictedSettingsManager() {
    }

    public final boolean isRestricted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (cleared || Build.VERSION.SDK_INT < 34) {
            return false;
        }
        try {
            int source = context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getPackageSource();
            boolean restricted = isRestrictedSource$app_githubDebug(source);
            if (restricted) {
                AppLogger.INSTANCE.info(TAG, "install flagged restricted (packageSource=" + source + ")");
            }
            return restricted;
        } catch (Throwable t) {
            AppLogger.INSTANCE.info(TAG, "install-source probe unavailable: " + t.getClass().getSimpleName());
            return false;
        }
    }

    public final boolean isRestrictedSource$app_githubDebug(int packageSource) {
        return packageSource == 3 || packageSource == 4;
    }

    public final Object clearWithShizuku(Context context, Continuation<? super Boolean> continuation) {
        boolean ok = false;
        if (ShizukuManager.INSTANCE.isReady()) {
            ShizukuManager.ProcessResult set = ShizukuManager.INSTANCE.runProcess(new String[]{"appops", "set", context.getPackageName(), "ACCESS_RESTRICTED_SETTINGS", "allow"}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L);
            if (set.getExitCode() == 0) {
                ShizukuManager.ProcessResult get = ShizukuManager.INSTANCE.runProcess(new String[]{"appops", "get", context.getPackageName(), "ACCESS_RESTRICTED_SETTINGS"}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L);
                if (get.getExitCode() == 0 && StringsKt.contains$default((CharSequence) get.getCombined(), (CharSequence) "allow", false, 2, (Object) null)) {
                    ok = true;
                }
                if (ok) {
                    cleared = true;
                }
                AppLogger.INSTANCE.info(TAG, "cleared restricted settings via Shizuku; ok=" + ok + " (" + StringsKt.trim((CharSequence) get.getCombined()).toString() + ")");
                return Boxing.boxBoolean(ok);
            }
            AppLogger.INSTANCE.warning(TAG, "appops set failed: exit=" + set.getExitCode() + StringUtils.SPACE + set.getCombined());
            return Boxing.boxBoolean(false);
        }
        AppLogger.INSTANCE.info(TAG, "clear skipped: Shizuku not ready");
        return Boxing.boxBoolean(false);
    }
}
