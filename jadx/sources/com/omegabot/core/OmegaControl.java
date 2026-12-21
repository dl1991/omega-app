package com.omegabot.core;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.omegabot.ui.OmegaRoutes;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import com.openminis.app.mibot.settings.Automation;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaControl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001aJ\u001e\u0010!\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001aJ\u0016\u0010#\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001fJ\u001e\u0010$\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005J\u0010\u0010%\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010)\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010*\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013¨\u0006+"}, d2 = {"Lcom/omegabot/core/OmegaControl;", "", "<init>", "()V", "AUTONOMY_SUGGEST", "", "AUTONOMY_SEMI", "AUTONOMY_FULL", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "_autonomy", "Lkotlinx/coroutines/flow/MutableStateFlow;", "autonomyFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getAutonomyFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "init", "", "autonomy", "setAutonomy", "level", "confirmPayments", "", "confirmMessages", "confirmOther", "setFlag", "key", "", "v", "flag", "def", "cap", "setCap", "proactiveModel", "_stopped", "stopped", "getStopped", "emergencyStop", "resume", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaControl {
    public static final int AUTONOMY_FULL = 2;
    public static final int AUTONOMY_SEMI = 1;
    public static final int AUTONOMY_SUGGEST = 0;
    public static final OmegaControl INSTANCE = new OmegaControl();
    private static final MutableStateFlow<Integer> _autonomy = StateFlowKt.MutableStateFlow(2);
    private static final StateFlow<Integer> autonomyFlow = FlowKt.asStateFlow(_autonomy);
    private static final MutableStateFlow<Boolean> _stopped = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> stopped = FlowKt.asStateFlow(_stopped);
    public static final int $stable = 8;

    private OmegaControl() {
    }

    public final SharedPreferences p(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getApplicationContext().getSharedPreferences(OmegaRoutes.CONTROL, 0);
    }

    public final StateFlow<Integer> getAutonomyFlow() {
        return autonomyFlow;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        _autonomy.setValue(Integer.valueOf(p(ctx).getInt("autonomy", 2)));
        if (!Automation.INSTANCE.isChosen(ctx)) {
            Automation.INSTANCE.set(ctx, _autonomy.getValue().intValue() == 2);
        }
    }

    public final int autonomy(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getInt("autonomy", 2);
    }

    public final void setAutonomy(Context ctx, int level) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        p(ctx).edit().putInt("autonomy", level).apply();
        _autonomy.setValue(Integer.valueOf(level));
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaControl omegaControl = this;
            Automation.INSTANCE.set(ctx, level == 2);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean confirmPayments(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getBoolean("confirm_pay", true);
    }

    public final boolean confirmMessages(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getBoolean("confirm_msg", false);
    }

    public final boolean confirmOther(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getBoolean("confirm_other", false);
    }

    public final void setFlag(Context ctx, String key, boolean v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        p(ctx).edit().putBoolean(key, v).apply();
    }

    public final boolean flag(Context ctx, String key, boolean def) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        return p(ctx).getBoolean(key, def);
    }

    public final int cap(Context ctx, String key) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        return p(ctx).getInt("cap_" + key, 0);
    }

    public final void setCap(Context ctx, String key, int v) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(key, "key");
        p(ctx).edit().putInt("cap_" + key, RangesKt.coerceAtLeast(v, 0)).apply();
    }

    public final String proactiveModel(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return p(ctx).getString("proactive_model", null);
    }

    public final StateFlow<Boolean> getStopped() {
        return stopped;
    }

    public final void emergencyStop(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        _stopped.setValue(true);
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaControl omegaControl = this;
            TaskRunQueue q = TaskRunQueue.INSTANCE.get(ctx);
            Iterable $this$forEach$iv = q.queue();
            for (Object element$iv : $this$forEach$iv) {
                q.cancel(((TaskRun) element$iv).getId());
            }
            TaskRun it = q.current();
            Result.m13175constructorimpl(it != null ? q.cancel(it.getId()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        OmegaPlanner.INSTANCE.cancelAll();
        ProactiveEngine.INSTANCE.pause(ctx, "紧急停止");
    }

    public final void resume(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        _stopped.setValue(false);
        ProactiveEngine.INSTANCE.resume(ctx);
    }
}
