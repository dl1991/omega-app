package com.openminis.app.diagnostics;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.view.FrameMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JankDiag.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/openminis/app/diagnostics/JankDiag$lifecycle$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityResumed", "", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "onActivityPaused", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JankDiag$lifecycle$1 implements Application.ActivityLifecycleCallbacks {
    JankDiag$lifecycle$1() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        JankDiag.resumed.incrementAndGet();
        Window w = activity.getWindow();
        if (JankDiag.frameListeners.containsKey(w)) {
            return;
        }
        Window.OnFrameMetricsAvailableListener listener = new Window.OnFrameMetricsAvailableListener() { // from class: com.openminis.app.diagnostics.JankDiag$lifecycle$1$$ExternalSyntheticLambda0
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                JankDiag$lifecycle$1.onActivityResumed$lambda$0(window, frameMetrics, i);
            }
        };
        JankDiag.frameListeners.put(w, listener);
        Handler handler = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            JankDiag$lifecycle$1 jankDiag$lifecycle$1 = this;
            Handler handler2 = JankDiag.bg;
            if (handler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bg");
                handler2 = null;
            }
            w.addOnFrameMetricsAvailableListener(listener, handler2);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        WindowManager.LayoutParams attrs = w.getAttributes();
        final float pref = attrs.preferredRefreshRate;
        final int mode = attrs.preferredDisplayModeId;
        final String name = activity.getClass().getSimpleName();
        Handler handler3 = JankDiag.bg;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bg");
        } else {
            handler = handler3;
        }
        handler.post(new Runnable() { // from class: com.openminis.app.diagnostics.JankDiag$lifecycle$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                JankDiag$lifecycle$1.onActivityResumed$lambda$2(name, pref, mode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResumed$lambda$0(Window window, FrameMetrics metrics, int i) {
        JankDiag jankDiag = JankDiag.INSTANCE;
        Intrinsics.checkNotNull(metrics);
        jankDiag.onFrame(metrics);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResumed$lambda$2(String $name, float $pref, int $mode) {
        AppLogger.INSTANCE.info("JankDiag", "[JankDiag] window activity=" + $name + " preferredRefreshRate=" + $pref + " preferredDisplayModeId=" + $mode);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        JankDiag.resumed.decrementAndGet();
        Window w = activity.getWindow();
        Window.OnFrameMetricsAvailableListener it = (Window.OnFrameMetricsAvailableListener) JankDiag.frameListeners.remove(w);
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                JankDiag$lifecycle$1 jankDiag$lifecycle$1 = this;
                w.removeOnFrameMetricsAvailableListener(it);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
