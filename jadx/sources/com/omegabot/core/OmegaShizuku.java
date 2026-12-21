package com.omegabot.core;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.autofill.HintConstants;
import com.openminis.app.offload.ShizukuManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OmegaProactiveService.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0002J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/omegabot/core/OmegaShizuku;", "", "<init>", "()V", "ready", "", "sh", "Lkotlin/Pair;", "", "cmd", "grantAll", "", "Lcom/omegabot/core/OmegaShizuku$Grant;", "ctx", "Landroid/content/Context;", "batteryExempt", "requestBatteryExemption", "Lkotlin/Result;", "", "requestBatteryExemption-IoAF18A", "(Landroid/content/Context;)Ljava/lang/Object;", "Grant", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaShizuku {
    public static final int $stable = 0;
    public static final OmegaShizuku INSTANCE = new OmegaShizuku();

    /* JADX INFO: compiled from: OmegaProactiveService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/omegabot/core/OmegaShizuku$Grant;", "", HintConstants.AUTOFILL_HINT_NAME, "", "ok", "", "detail", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getOk", "()Z", "getDetail", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Grant {
        public static final int $stable = 0;
        private final String detail;
        private final String name;
        private final boolean ok;

        public static /* synthetic */ Grant copy$default(Grant grant, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = grant.name;
            }
            if ((i & 2) != 0) {
                z = grant.ok;
            }
            if ((i & 4) != 0) {
                str2 = grant.detail;
            }
            return grant.copy(str, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        public final Grant copy(String name, boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(detail, "detail");
            return new Grant(name, ok, detail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Grant)) {
                return false;
            }
            Grant grant = (Grant) other;
            return Intrinsics.areEqual(this.name, grant.name) && this.ok == grant.ok && Intrinsics.areEqual(this.detail, grant.detail);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Boolean.hashCode(this.ok)) * 31) + this.detail.hashCode();
        }

        public String toString() {
            return "Grant(name=" + this.name + ", ok=" + this.ok + ", detail=" + this.detail + ")";
        }

        public Grant(String name, boolean ok, String detail) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.name = name;
            this.ok = ok;
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getOk() {
            return this.ok;
        }
    }

    private OmegaShizuku() {
    }

    public final boolean ready() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaShizuku omegaShizuku = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ShizukuManager.INSTANCE.isReady()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final Pair<Boolean, String> sh(String cmd) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaShizuku omegaShizuku = this;
            boolean z = true;
            ShizukuManager.ProcessResult r = ShizukuManager.INSTANCE.runProcess(new String[]{"sh", "-c", cmd}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 8000L);
            if (r.getExitCode() != 0) {
                z = false;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(TuplesKt.to(Boolean.valueOf(z), StringsKt.take(StringsKt.trim((CharSequence) (r.getStdout() + r.getStderr())).toString(), 200)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            String message = it.getMessage();
            if (message == null) {
                message = "error";
            }
            objM13175constructorimpl = TuplesKt.to(false, message);
        }
        return (Pair) objM13175constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x014d  */
    public final List<Grant> grantAll(Context ctx) {
        Object objM13175constructorimpl;
        String svc;
        String str;
        ServiceInfo serviceInfo;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!ready()) {
            return CollectionsKt.listOf(new Grant("Shizuku", false, "Shizuku 未就绪：请先在 Shizuku 中授权 Omega"));
        }
        String pkg = ctx.getPackageName();
        String nls = pkg + "/com.openminis.app.offload.MinisNotificationListenerService";
        List out = new ArrayList();
        grantAll$g(out, "使用情况访问", "appops set " + pkg + " GET_USAGE_STATS allow");
        grantAll$g(out, "WRITE_SECURE_SETTINGS", "pm grant " + pkg + " android.permission.WRITE_SECURE_SETTINGS");
        grantAll$g(out, "通知读取", "cmd notification allow_listener " + nls);
        grantAll$g(out, "电池优化豁免", "dumpsys deviceidle whitelist +" + pkg);
        grantAll$g(out, "悬浮窗", "appops set " + pkg + " SYSTEM_ALERT_WINDOW allow");
        grantAll$g(out, "后台运行", "appops set " + pkg + " RUN_ANY_IN_BACKGROUND allow");
        grantAll$g(out, "通知权限", "pm grant " + pkg + " android.permission.POST_NOTIFICATIONS");
        grantAll$g(out, "日历", "pm grant " + pkg + " android.permission.READ_CALENDAR");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaShizuku omegaShizuku = this;
            ServiceInfo[] serviceInfoArr = ctx.getPackageManager().getPackageInfo(pkg, 4).services;
            if (serviceInfoArr != null) {
                int length = serviceInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        serviceInfo = null;
                        break;
                    }
                    serviceInfo = serviceInfoArr[i];
                    if (Intrinsics.areEqual(serviceInfo.permission, "android.permission.BIND_ACCESSIBILITY_SERVICE")) {
                        break;
                    }
                    i++;
                }
                if (serviceInfo != null) {
                    svc = serviceInfo.name;
                } else {
                    svc = null;
                }
            } else {
                svc = null;
            }
            if (svc != null) {
                String it = svc;
                str = pkg + "/" + it;
            } else {
                str = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String a11y = (String) objM13175constructorimpl;
        if (a11y != null) {
            String cur = Settings.Secure.getString(ctx.getContentResolver(), "enabled_accessibility_services");
            if (cur == null) {
                cur = "";
            }
            if (StringsKt.contains$default((CharSequence) cur, (CharSequence) a11y, false, 2, (Object) null)) {
                out.add(new Grant("无障碍服务", true, "已开启"));
            } else {
                String next = StringsKt.isBlank(cur) ? a11y : cur + ":" + a11y;
                grantAll$g(out, "无障碍服务", "settings put secure enabled_accessibility_services '" + next + "' && settings put secure accessibility_enabled 1");
            }
        }
        return out;
    }

    private static final void grantAll$g(List<Grant> list, String name, String cmd) {
        Pair<Boolean, String> pairSh = INSTANCE.sh(cmd);
        boolean ok = pairSh.component1().booleanValue();
        String d = pairSh.component2();
        list.add(new Grant(name, ok, d));
    }

    public final boolean batteryExempt(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaShizuku omegaShizuku = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(((PowerManager) ctx.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(ctx.getPackageName())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    /* JADX INFO: renamed from: requestBatteryExemption-IoAF18A, reason: not valid java name */
    public final Object m9039requestBatteryExemptionIoAF18A(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaShizuku omegaShizuku = this;
            ctx.startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + ctx.getPackageName())).addFlags(268435456));
            return Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
