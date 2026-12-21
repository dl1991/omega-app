package com.openminis.app.mibot.settings;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.tool.LinkPolicy;
import com.omegabot.core.OmegaSelfCheck;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.offload.MinisNotificationListenerService;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import rikka.shizuku.Shizuku;

/* JADX INFO: compiled from: Capabilities.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000f\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/settings/Capabilities;", "", "<init>", "()V", "batteryExempt", "", "ctx", "Landroid/content/Context;", "a11y", Routes.SHIZUKU, "()Ljava/lang/Boolean;", "root", "list", "", "Lcom/openminis/app/mibot/settings/Capabilities$Cap;", "Cap", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Capabilities {
    public static final int $stable = 0;
    public static final Capabilities INSTANCE = new Capabilities();

    /* JADX INFO: compiled from: Capabilities.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JD\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/openminis/app/mibot/settings/Capabilities$Cap;", "", "key", "", HintConstants.AUTOFILL_HINT_NAME, "granted", "", "usedFor", Routes.SETTINGS, "Landroid/content/Intent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Landroid/content/Intent;)V", "getKey", "()Ljava/lang/String;", "getName", "getGranted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getUsedFor", "getSettings", "()Landroid/content/Intent;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Landroid/content/Intent;)Lcom/openminis/app/mibot/settings/Capabilities$Cap;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cap {
        public static final int $stable = 8;
        private final Boolean granted;
        private final String key;
        private final String name;
        private final Intent settings;
        private final String usedFor;

        public static /* synthetic */ Cap copy$default(Cap cap, String str, String str2, Boolean bool, String str3, Intent intent, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cap.key;
            }
            if ((i & 2) != 0) {
                str2 = cap.name;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                bool = cap.granted;
            }
            Boolean bool2 = bool;
            if ((i & 8) != 0) {
                str3 = cap.usedFor;
            }
            String str5 = str3;
            if ((i & 16) != 0) {
                intent = cap.settings;
            }
            return cap.copy(str, str4, bool2, str5, intent);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getGranted() {
            return this.granted;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUsedFor() {
            return this.usedFor;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Intent getSettings() {
            return this.settings;
        }

        public final Cap copy(String key, String name, Boolean granted, String usedFor, Intent settings) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(usedFor, "usedFor");
            return new Cap(key, name, granted, usedFor, settings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cap)) {
                return false;
            }
            Cap cap = (Cap) other;
            return Intrinsics.areEqual(this.key, cap.key) && Intrinsics.areEqual(this.name, cap.name) && Intrinsics.areEqual(this.granted, cap.granted) && Intrinsics.areEqual(this.usedFor, cap.usedFor) && Intrinsics.areEqual(this.settings, cap.settings);
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.name.hashCode()) * 31) + (this.granted == null ? 0 : this.granted.hashCode())) * 31) + this.usedFor.hashCode()) * 31) + (this.settings != null ? this.settings.hashCode() : 0);
        }

        public String toString() {
            return "Cap(key=" + this.key + ", name=" + this.name + ", granted=" + this.granted + ", usedFor=" + this.usedFor + ", settings=" + this.settings + ")";
        }

        public Cap(String key, String name, Boolean granted, String usedFor, Intent settings) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(usedFor, "usedFor");
            this.key = key;
            this.name = name;
            this.granted = granted;
            this.usedFor = usedFor;
            this.settings = settings;
        }

        public final Boolean getGranted() {
            return this.granted;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getName() {
            return this.name;
        }

        public final Intent getSettings() {
            return this.settings;
        }

        public final String getUsedFor() {
            return this.usedFor;
        }
    }

    private Capabilities() {
    }

    public final boolean batteryExempt(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            Capabilities capabilities = this;
            Object systemService = ctx.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(((PowerManager) systemService).isIgnoringBatteryOptimizations(ctx.getPackageName())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final boolean a11y(Context ctx) {
        Object objM13175constructorimpl;
        String it;
        try {
            Result.Companion companion = Result.INSTANCE;
            Capabilities capabilities = this;
            String flat = Settings.Secure.getString(ctx.getContentResolver(), "enabled_accessibility_services");
            if (flat == null) {
                flat = "";
            }
            boolean z = true;
            Iterable $this$any$iv = StringsKt.split$default((CharSequence) flat, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                z = false;
            } else {
                Iterator it2 = $this$any$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    it = (String) element$iv;
                } while (!StringsKt.equals(it, MinisAccessibilityService.INSTANCE.getSERVICE_ID(), true));
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final Boolean shizuku() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Capabilities capabilities = this;
            boolean z = false;
            if (Shizuku.pingBinder() && Shizuku.checkSelfPermission() == 0) {
                z = true;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        return (Boolean) objM13175constructorimpl;
    }

    private final boolean root() {
        Object objM13175constructorimpl;
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"/system/xbin/su", "/system/bin/su", "/sbin/su", "/debug_ramdisk/su", "/data/adb/magisk"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            Capabilities capabilities = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(new File(it).exists()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            if (((Boolean) objM13175constructorimpl).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final List<Cap> list(Context ctx) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Uri pkg = Uri.parse("package:" + ctx.getPackageName());
        AlarmManager am = (AlarmManager) ctx.getSystemService(AlarmManager.class);
        Cap[] capArr = new Cap[8];
        capArr[0] = new Cap("a11y", "无障碍", Boolean.valueOf(a11y(ctx)), "后台操控 App、虚拟屏；（App 内自动登录尚未接入，见下方说明）", new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        boolean zCanScheduleExactAlarms = true;
        capArr[1] = new Cap("notif", "通知使用权", Boolean.valueOf(MinisNotificationListenerService.INSTANCE.isEnabled(ctx)), "读取你本机短信 App 通知里的验证码，自动填入登录页", new Intent(MinisNotificationListenerService.SETTINGS_ACTION));
        capArr[2] = new Cap("overlay", "悬浮窗", Boolean.valueOf(Settings.canDrawOverlays(ctx)), "后台任务进度气泡", new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", pkg));
        capArr[3] = new Cap("sms", "短信读取", null, "未申请 READ_SMS（应用商店政策）；改用通知使用权读取验证码", null);
        capArr[4] = new Cap(Routes.SHIZUKU, "Shizuku / ADB", shizuku(), "虚拟屏与后台操控的高权限通道", null);
        capArr[5] = new Cap("root", "Root", Boolean.valueOf(root()), "检测到 su 时仅显示，Omega 不主动使用 root", null);
        capArr[6] = new Cap(OmegaSelfCheck.ACT_BATTERY, "后台无限制（电池优化豁免）", Boolean.valueOf(batteryExempt(ctx)), "邮箱保活与探针在省电模式下也照常运行", new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", pkg));
        if (Build.VERSION.SDK_INT < 31) {
            boolValueOf = Boolean.valueOf(zCanScheduleExactAlarms);
        } else if (am != null) {
            zCanScheduleExactAlarms = am.canScheduleExactAlarms();
            boolValueOf = Boolean.valueOf(zCanScheduleExactAlarms);
        } else {
            boolValueOf = null;
        }
        capArr[7] = new Cap(NotificationCompat.CATEGORY_ALARM, "精确闹钟", boolValueOf, "定时任务准点触发", Build.VERSION.SDK_INT >= 31 ? new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", pkg) : list$app(pkg));
        return CollectionsKt.listOf((Object[]) capArr);
    }

    private static final Intent list$app(Uri pkg) {
        return new Intent(LinkPolicy.APP_DETAILS, pkg);
    }
}
